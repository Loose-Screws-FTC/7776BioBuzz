package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.Servo;

public class Hood {
    private Servo angleServo;
    private Servo positionServo;
    private double targetAngle = 0;

    public void Init(Servo _angleServo, Servo _positionServo) {
        this.angleServo = _angleServo;
        this.positionServo = _positionServo;
    }

    public void SetAngle(double angle) {
        this.targetAngle = angle;
        this.angleServo.setPosition(angle);
        Globals.telemetry.addData("target hood angle", angle);
    }

    public double GetTargetAngle() {
        return this.targetAngle;
    }

    public void SetPositionRaw(double position) {
        this.positionServo.setPosition(position);
    }

    public void SetPosition(HoodPosition position) {
        switch (position) {
            case NECTAR:
                this.positionServo.setPosition(0.46);
                break;
            case POLLEN:
                this.positionServo.setPosition(0.7);
                break;
        }
    }

    public void Stop() {
        double angleServerPosition = this.angleServo.getPosition();
        double positionServoPosition = this.positionServo.getPosition();
        this.angleServo.setPosition(angleServerPosition);
        this.positionServo.setPosition(positionServoPosition);
    }
}