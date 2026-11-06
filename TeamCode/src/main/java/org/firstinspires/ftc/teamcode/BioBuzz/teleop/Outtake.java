package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

public class Outtake {
    private DcMotor motor;
    private CRServo servo;

    public void Init(DcMotor _motor, CRServo _servo) {
        this.motor = _motor;
        this.servo = _servo;
    }

    public void SetMotorPower(double power) {
        this.motor.setPower(power);
    }

    public void SetServoPower(double power) {
        this.servo.setPower(power);
    }

    public void Stop() {
        this.motor.setPower(0);
        this.servo.setPower(0);
    }
}
