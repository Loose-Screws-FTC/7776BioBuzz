package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

@Config
public class Swivel implements Component {
    public static double MIN_ANGLE = Math.toRadians(-15);
    public static double MAX_ANGLE = Math.toRadians(15);
//    public static double MIN_ANGLE = Math.toRadians(-180);
//    public static double MAX_ANGLE = Math.toRadians(180);
    public static double pointsPerRadian = 145.1 / (Math.PI * 2) * (156.0/24.0);
    // points per revolution of 1150 rpm gobilda motor converted to radians * tooth ratio of pulley

    public static double VelP = 40;
    public static double VelI = 0;
    public static double VelD = 0;

    DcMotorEx motor;
    PIDFController controller;
    double targetAngle = 0;

    public void Init(DcMotorEx swivelMotor) {
        this.motor = swivelMotor;

        this.controller = new PIDFController(0, 0, 0, 0,
                () -> -this.motor.getCurrentPosition(),
                (double power) -> this.motor.setPower(power));

        this.motor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        this.motor.setTargetPosition(0);
        this.motor.setDirection(DcMotorSimple.Direction.REVERSE);
        this.motor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        this.motor.setPower(1);
//        this.motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public boolean HasFullRange() {
        return MIN_ANGLE <= -Math.PI && MAX_ANGLE >= Math.PI;
    }

    public double GetCurrentAngle() {
        return this.motor.getCurrentPosition() / pointsPerRadian;
    }

    public double GetTargetAngle() {
        return this.targetAngle;
    }

    public void SetTargetAngle(double angle) {
        if (this.HasFullRange()) {
            double currentAngle = this.GetCurrentAngle();
            double normalizedTarget = AngleUnit.normalizeRadians(angle);
            double TwoPi = 2 * Math.PI;
            double revolutions = Math.ceil(Math.abs(currentAngle) / TwoPi);
            double upperTarget = revolutions * TwoPi + normalizedTarget;
            double lowerTarget = upperTarget - TwoPi;
            double upperDeviation = Math.abs(upperTarget - currentAngle);
            double lowerDeviation = Math.abs(lowerTarget - currentAngle);
            boolean upperAcceptable = upperTarget <= MAX_ANGLE;
            boolean lowerAcceptable = lowerTarget >= MIN_ANGLE;
            if (!lowerAcceptable || (upperDeviation < lowerDeviation && upperAcceptable)) {
                this.targetAngle = upperTarget;
            } else {
                this.targetAngle = lowerTarget;
            }
        } else {
            angle = AngleUnit.normalizeRadians(angle);
            if (angle > MAX_ANGLE) {
                angle = MAX_ANGLE;
            } else if (angle < MIN_ANGLE) {
                angle = MIN_ANGLE;
            }
            this.targetAngle = angle;
        }
    }

    public double GetAngularVelocity() {
        return this.motor.getVelocity() / pointsPerRadian;
    }

    public void Start() {}

    public void Update() {
        double targetPosition = this.targetAngle * pointsPerRadian;
        this.motor.setTargetPosition((int)targetPosition);
//        this.controller.SetTarget();
//        this.controller.Update(Globals.dt);
        Globals.packet.put("swivelpos", this.motor.getCurrentPosition());
        Globals.packet.put("swiveltarget", targetPosition);
        Globals.packet.put("swivelangle", Math.toDegrees(this.targetAngle));
//        this.controller.P = VelP;
//        this.controller.I = VelI;
//        this.controller.D = VelD;
    }

    public void Stop() {
        this.motor.setPower(0);
    }
}
