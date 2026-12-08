package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AngularVelocity;

public class Drive implements Component {
    private static final double TARGET_ANGULAR_VELOCITY = 0.2;
    private static final double BRAKE_TURN_POWER = 0.1;
    private DcMotorEx fl;
    private DcMotorEx fr;
    private DcMotorEx bl;
    private DcMotorEx br;
    private Gamepad gamepad1;
    private IMU imu;
    private boolean runningTeleop = false;
    private boolean slowMode = false;
    private double reduceTwitch = 0.0;

    private boolean drivingToPosition = false;
    private Vector2 targetPosition = new Vector2(0, 0);
    private double targetRotation = Double.NaN;

    private Vector2 currentPosition = new Vector2(0, 0);
    private double currentRotation = 0;
    private AngularVelocity angularVelocity = new AngularVelocity();

    public void Init(DcMotorEx _fl, DcMotorEx _fr, DcMotorEx _bl, DcMotorEx _br, Gamepad _gamepad1, IMU _imu, boolean _runningTeleop) {
        this.fl = _fl;
        this.fr = _fr;
        this.bl = _bl;
        this.br = _br;
        this.gamepad1 = _gamepad1;
        this.imu = _imu;
        this.runningTeleop = _runningTeleop;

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

    private double Clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    private double ComputeTurnPower(double angleDeviation) {
        return angleDeviation * 0.35;
    }

    public void DriveFieldSpace(double fieldX, double fieldY, double rotation) {
        double tempX = fieldX * Math.cos(-currentRotation) - fieldY * Math.sin(-currentRotation);
        double tempY = fieldX * Math.sin(-currentRotation) + fieldY * Math.cos(-currentRotation);

        double turnPower = 0;
        if (rotation != 0) {
            turnPower = rotation;
            targetRotation = Double.NaN;
        } else if (!Double.isNaN(targetRotation)) {
            double angleDeviation = AngleUnit.normalizeRadians(currentRotation - targetRotation);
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

        if (this.slowMode) {
            flPower *= 0.5;
            frPower *= 0.5;
            blPower *= 0.5;
            brPower *= 0.5;
        }

        this.fl.setPower(flPower);
        this.fr.setPower(frPower);
        this.bl.setPower(blPower);
        this.br.setPower(brPower);
    }

    public void SetSlowMode(boolean enabled) {
        this.slowMode = enabled;
    }

    public void GoToPosition(Vector2 position, double rotation) {
        this.targetPosition = position;
        this.targetRotation = rotation;
        this.drivingToPosition = true;
    }

    public double DistToTargetPosition() {
        double positionalDistance = this.currentPosition.DistanceTo(this.targetPosition);
        double rotationalDistance = Math.abs(this.currentRotation - this.targetRotation);
        return positionalDistance + rotationalDistance;
    }

    private double GetFastestRouteToRotation(double targetRotation) {
        double currRot = this.currentRotation;
        Vector2 leftPoint = new Vector2(Math.cos(currRot - 1), Math.sin(currRot - 1));
        Vector2 rightPoint = new Vector2(Math.cos(currRot + 1), Math.sin(currRot + 1));
        Vector2 targetPoint = new Vector2(Math.cos(targetRotation), Math.sin(targetRotation));
        double leftDistance = leftPoint.DistanceTo(targetPoint);
        double rightDistance = rightPoint.DistanceTo(targetPoint);
        if (leftDistance < rightDistance) {
            return -1;
        } else {
            return 1;
        }
    }

    private void LoopTeleOp(double dt) {
        Vector2 driveVector = new Vector2(gamepad1.left_stick_x, -gamepad1.left_stick_y);
        driveVector.MultiplyScalar(this.reduceTwitch);
        double rotation = gamepad1.right_stick_x * this.reduceTwitch;
        this.DriveFieldSpace(driveVector.GetX(), driveVector.GetY(), rotation);
        if (Double.isNaN(targetRotation)) {
            double angularSpeed = Math.abs(angularVelocity.xRotationRate);
            if (angularSpeed < TARGET_ANGULAR_VELOCITY) {
                targetRotation = currentRotation;
            }
        }
        this.reduceTwitch = Math.min(1, this.reduceTwitch + dt * 5);
    }

    private void SubLoop() {
        this.angularVelocity = imu.getRobotAngularVelocity(AngleUnit.RADIANS);
        this.currentRotation = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);

        if (this.drivingToPosition) {
            Vector2 driveVector = new Vector2(this.targetPosition.GetX() - this.currentPosition.GetX(), this.targetPosition.GetY() - this.currentPosition.GetY());
            double rotation = this.GetFastestRouteToRotation(this.targetRotation);
            this.DriveFieldSpace(driveVector.GetX(), driveVector.GetY(), rotation);
        }

//        Globals.telemetry.addData("fl (mA)", this.fl.getCurrent(CurrentUnit.MILLIAMPS));
//        Globals.telemetry.addData("fr (mA)", this.fr.getCurrent(CurrentUnit.MILLIAMPS));
//        Globals.telemetry.addData("bl (mA)", this.bl.getCurrent(CurrentUnit.MILLIAMPS));
//        Globals.telemetry.addData("fr (mA)", this.br.getCurrent(CurrentUnit.MILLIAMPS));
    }

    public double GetRotation() {
        return this.currentRotation;
    }

    public AngularVelocity GetAngularVelocity() {
        return this.angularVelocity;
    }

    public void Update() {
        this.SubLoop();
        if (runningTeleop) {
            this.LoopTeleOp(Globals.dt);
        }
    }

    public void Stop() {
        this.fl.setPower(0);
        this.fr.setPower(0);
        this.bl.setPower(0);
        this.br.setPower(0);
    }
}
