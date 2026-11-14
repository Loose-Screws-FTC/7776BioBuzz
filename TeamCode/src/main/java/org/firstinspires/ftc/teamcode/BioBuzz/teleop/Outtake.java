package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Outtake {
    private DcMotor motor;
    private CRServo servo;
    private DcMotor servoEncoder;
    private Telemetry telemetry;
    private double targetPosition = 0;

    public void Init(DcMotor _motor, CRServo _servo, DcMotor _servoEncoder, Telemetry telemetry) {
        this.motor = _motor;
        this.servo = _servo;
        this.servoEncoder = _servoEncoder;
        this.telemetry = telemetry;

        this.motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        servoEncoder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        servoEncoder.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void SetMotorPower(double power) {
        this.motor.setPower(power);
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

        this.servo.setPower(diff / 8192);
        this.telemetry.addData("encode pos", currentPosition);
    }

    public void Stop() {
        this.motor.setPower(0);
        this.servo.setPower(0);
    }
}
