package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Outtake {
    private DcMotorEx motor;
    private CRServo servo;
    private DcMotor servoEncoder;
    private double targetPosition = 0;
    private Hood hood;
    private double lastServoPosition = 0;

    public void Init(DcMotorEx motor, CRServo servo, DcMotor servoEncoder, Hood hood) {
        this.motor = motor;
        this.servo = servo;
        this.servoEncoder = servoEncoder;
        this.hood = hood;

        this.motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        servoEncoder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        servoEncoder.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void SetMotorSpeed(double speed) {
        if (hood.GetPosition() == HoodPosition.NECTAR) {
            speed *= 1.3;
        }
        this.motor.setPower(1);
        this.motor.setVelocity(speed * 6000);
    }

    public void SetServoPower(double power) {
        this.servo.setPower(power);
    }

    public double GetServoTargetPosition() {
        return this.targetPosition / 8192;
    }

    public void RunServoToPosition(double position) {
        this.targetPosition = position * 8192;
    }

    public void Update() {
        double currentPosition = this.servoEncoder.getCurrentPosition();
        double diff = this.targetPosition - currentPosition;
        double velocity = currentPosition - lastServoPosition;
//        currentPosition += velocity * 40;

        this.servo.setPower(diff / 8192 * 1.5);
        Globals.telemetry.addData("encode pos", currentPosition);
    }

    public void Stop() {
        this.motor.setPower(0);
        this.servo.setPower(0);
    }
}
