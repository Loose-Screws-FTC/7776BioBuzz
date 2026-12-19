package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AngularVelocity;
import org.firstinspires.ftc.robotcore.external.navigation.Position;

@Config
public class Drive implements Component {
    public static double TARGET_ANGULAR_VELOCITY = 0.2;
    public static double BRAKE_TURN_POWER = 0.1;
    public static double TurnPowerPerRadian = 0.8;
    public static double TwitchReduceTime = 0.2;
    public static double TargetMargin = 1.0;
    public static double AngularDistanceWeight = 5.0;
    private DcMotorEx fl;
    private DcMotorEx fr;
    private DcMotorEx bl;
    private DcMotorEx br;
    private Gamepad gamepad1;
    private IMU imu;
    private double reduceTwitch = 0.0;
    public double maxSpeed = 1.0;

    private Position targetPosition = null;
    private double targetRotation = Double.NaN;

    private AngularVelocity angularVelocity = new AngularVelocity();

    public void Init(DcMotorEx _fl, DcMotorEx _fr, DcMotorEx _bl, DcMotorEx _br, Gamepad _gamepad1, IMU _imu) {
        this.fl = _fl;
        this.fr = _fr;
        this.bl = _bl;
        this.br = _br;
        this.gamepad1 = _gamepad1;
        this.imu = _imu;

        this.fl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        this.fr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        this.bl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        this.br.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        this.bl.setDirection(DcMotorSimple.Direction.REVERSE);
        this.fl.setDirection(DcMotorSimple.Direction.REVERSE);

        this.fl.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        this.fr.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        this.bl.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        this.br.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    private double ComputeTurnPower(double angleDeviation) {
        return angleDeviation * TurnPowerPerRadian;
    }

    public void DriveFieldSpace(double fieldX, double fieldY, double rotation) {
        double currRot = Globals.getYaw();
        double tempX = fieldX * Math.cos(-currRot) - fieldY * Math.sin(-currRot);
        double tempY = fieldX * Math.sin(-currRot) + fieldY * Math.cos(-currRot);

        double turnPower;
        if (rotation != 0) {
            turnPower = rotation;
            targetRotation = Double.NaN;
        } else if (!Double.isNaN(targetRotation)) {
            Globals.packet.put("targetRotation", targetRotation);
            double angleDeviation = AngleUnit.normalizeRadians(currRot - targetRotation);
            turnPower = ComputeTurnPower(angleDeviation);
        } else {
            if (angularVelocity.xRotationRate > 0) {
                turnPower = BRAKE_TURN_POWER;
            } else {
                turnPower = -BRAKE_TURN_POWER;
            }
        }
        turnPower *= this.reduceTwitch;

        double flPower = tempY + tempX + turnPower;
        double frPower = tempY - tempX - turnPower;
        double blPower = tempY - tempX + turnPower;
        double brPower = tempY + tempX - turnPower;
        double maxPower = Math.max(
            Math.max(Math.abs(flPower), Math.abs(frPower)),
            Math.max(Math.abs(blPower), Math.abs(brPower))
        );
        if (maxPower > 1) {
            flPower /= maxPower;
            frPower /= maxPower;
            blPower /= maxPower;
            brPower /= maxPower;
        }

        flPower *= maxSpeed;
        frPower *= maxSpeed;
        blPower *= maxSpeed;
        brPower *= maxSpeed;

        this.fl.setPower(flPower);
        this.fr.setPower(frPower);
        this.bl.setPower(blPower);
        this.br.setPower(brPower);
    }

    public void GoToTarget(Position position, double rotation) {
        this.targetPosition = position;
        this.targetRotation = rotation;
    }

    public double GetDistToTarget() {
        double positionalDistance = 0;
        if (this.targetPosition != null) {
            Position currentPos = Globals.pose.getPosition();
            positionalDistance = Utils.Distance(this.targetPosition, currentPos);
        }
        double rotationalDistance = 0;
        if (!Double.isNaN(this.targetRotation)) {
            rotationalDistance = Math.abs(Globals.getYaw() - this.targetRotation);
        }
        return positionalDistance + rotationalDistance * AngularDistanceWeight;
    }

    public boolean IsAtTarget() {
        return this.GetDistToTarget() < TargetMargin;
    }

    public void SetTargetAngle(double angle) {
        this.targetRotation = angle;
    }

    public Vector2 ComputeDriveInput(Position currentPos, Position targetPos) {
        return new Vector2(targetPos.x - currentPos.x, targetPos.y - currentPos.y);
    }

    public void Start() {}

    public void Update() {
        this.reduceTwitch = Math.min(1, this.reduceTwitch + Globals.dt / TwitchReduceTime);

        this.angularVelocity = imu.getRobotAngularVelocity(AngleUnit.RADIANS);

        Vector2 driveInput;
        double turnInput;
        if (this.targetPosition != null) {
            driveInput = this.ComputeDriveInput(Globals.pose.getPosition(), this.targetPosition);
            turnInput = 0;
        } else if (Globals.opmodeType == OpmodeType.TELEOP) {
            driveInput = new Vector2(-gamepad1.left_stick_x, gamepad1.left_stick_y);
            turnInput = gamepad1.right_stick_x;

            if (Double.isNaN(targetRotation)) {
                double angularSpeed = Math.abs(angularVelocity.xRotationRate);
                if (angularSpeed < TARGET_ANGULAR_VELOCITY) {
                    targetRotation = Globals.getYaw();
                }
            }
        } else {
            driveInput = new Vector2(0, 0);
            turnInput = 0;
        }

        driveInput.MultiplyScalar(this.reduceTwitch);
        turnInput *= this.reduceTwitch;

        this.DriveFieldSpace(driveInput.GetX(), driveInput.GetY(), turnInput);
    }

    public void HaltMotors() {
        this.fl.setPower(0);
        this.fr.setPower(0);
        this.bl.setPower(0);
        this.br.setPower(0);
    }

    public void Stop() {
        this.HaltMotors();
    }
}
