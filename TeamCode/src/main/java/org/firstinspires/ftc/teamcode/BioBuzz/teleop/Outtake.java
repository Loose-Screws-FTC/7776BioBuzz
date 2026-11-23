package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class Outtake {
    private DcMotorEx motor;
    private CRServo servo;
    private DcMotor servoEncoder;
    PIDFController servoController;
    private Hood hood;

    // in half turns
    private int lifterCycles = 0;
    // in (-1, 1), as a fraction of a rotation
    private double lifterOffset = 0;

    public void Init(DcMotorEx motor, CRServo servo, DcMotor servoEncoder, Hood hood) {
        this.motor = motor;
        this.servo = servo;
        this.servoEncoder = servoEncoder;
        this.hood = hood;

        this.motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        servoEncoder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        servoEncoder.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        servoController = new PIDFController(
                1.5 / 8192, 0, 0, 0,
                () -> this.servoEncoder.getCurrentPosition(),
                (double power) -> this.servo.setPower(power)
        );
    }

    public void SetMotorSpeed(double speed) {
        if (hood.GetPosition() == HoodPosition.NECTAR) {
            speed *= 1.3;
        }
        this.motor.setPower(1);
        this.motor.setVelocity(speed * 6000);
    }

    public void AddLifterCycles(int cycles) {
        this.lifterCycles += cycles;
        this.lifterOffset = 0;
    }

    public void AddLifterOffset(double offset) {
        this.lifterOffset += offset;
    }

    public void Update(double dt) {
        this.servoController.SetTarget(this.lifterCycles * 4096 + this.lifterOffset * 8192);
        this.servoController.Update(dt);
    }

    public void Stop() {
        this.motor.setPower(0);
        this.servo.setPower(0);
    }
}
