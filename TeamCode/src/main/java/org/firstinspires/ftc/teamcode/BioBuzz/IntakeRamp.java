package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

import java.util.Set;

public class IntakeRamp {
    private static final int RAMP_EXTEND_TICKS = 8192;
    private CRServo servo;
    private DcMotor servoEncoder;
    private PIDFController servoController;

    public IntakeRamp(CRServo servo, DcMotor servoEncoder) {
        this.servo = servo;
        this.servoEncoder = servoEncoder;

        servoEncoder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        servoEncoder.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        servoController = new PIDFController(
                -2.0 / 8192, 0, 0, 0,
                () -> this.servoEncoder.getCurrentPosition(),
                (double power) -> this.servo.setPower(power)
        );
    }

    public void SetPosition(double position) {
        if (this.servoController != null) this.servoController.SetTarget(position);
    }

    public void Retract() {
        SetPosition(0);
        this.servo.setPower(0);
    }

    public void TestExtend() {
        this.servoController = null;
        this.servo.setPower(0.025);
    }

    public void Extend() {
        SetPosition(RAMP_EXTEND_TICKS);
        this.servo.setPower(-0.025);
    }

    public void Update(double dt) {
        Globals.telemetry.addData("intake ramp", this.servoEncoder.getCurrentPosition());
        if (this.servoController != null) this.servoController.Update(dt);
    }
    
    public void Stop() {}
}
