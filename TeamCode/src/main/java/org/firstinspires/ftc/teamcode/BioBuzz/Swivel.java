package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.DcMotorEx;

public class Swivel {
    private final static double MIN_ANGLE = Math.toRadians(-30);
    private final static double MAX_ANGLE = Math.toRadians(-30);
    // get a real value for this number
    private final static double pointsPerRadian = 100;

    DcMotorEx swivelMotor;
    double targetAngle = 0;

    public void Init(DcMotorEx swivelMotor) {
        this.swivelMotor = swivelMotor;

        // made up numbers, should be replaced
        this.swivelMotor.setPositionPIDFCoefficients(15);
        this.swivelMotor.setVelocityPIDFCoefficients(15, 0, 5, 0);

        this.swivelMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        this.swivelMotor.setTargetPosition(0);
        this.swivelMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        this.swivelMotor.setPower(1);
    }

    public double GetCurrentAngle() {
        return this.swivelMotor.getCurrentPosition() / pointsPerRadian;
    }

    public double GetTargetAngle() {
        return this.targetAngle;
    }

    public void SetTargetAngle(double angle) {
        if (angle < MIN_ANGLE) angle = MIN_ANGLE;
        if (angle > MAX_ANGLE) angle = MAX_ANGLE;
        this.targetAngle = angle * pointsPerRadian;
    }

    public double GetAngularVelocity() {
        return this.swivelMotor.getVelocity() / pointsPerRadian;
    }

    public void Update() {
        /*
        double currentPosition = this.GetCurrentPosition();
        double error = this.targetPosition - currentPosition;

        double kP = 0.01;
        double power = kP * error;

        power = Math.max(-1.0, Math.min(1.0, power));

        this.swivelMotor.setPower(power);
         */
        this.swivelMotor.setTargetPosition((int)this.targetAngle);
    }

    public void Stop() {
        this.swivelMotor.setPower(0);
    }
}
