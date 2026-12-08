package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.hardware.DcMotorEx;

public class Swivel implements Component {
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
        this.targetAngle = angle;
    }

    public double GetAngularVelocity() {
        return this.swivelMotor.getVelocity() / pointsPerRadian;
    }

    public void Update() {
        int targetPosition = (int)(this.targetAngle * pointsPerRadian);
        this.swivelMotor.setTargetPosition(targetPosition);
    }

    public void Stop() {
        this.swivelMotor.setPower(0);
    }
}
