package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.Servo;

public class Hood {
    private Servo angleServo;
    private Servo positionServo;

    public void Init(Servo _angleServo, Servo _positionServo) {
        this.angleServo = _angleServo;
        this.positionServo = _positionServo;
    }

    public void SetAngle(double angle) {
        this.angleServo.setPosition(angle);
    }

    public void SetPositionRaw(double position) {
        this.positionServo.setPosition(position);
    }

    public void SetPosition(HoodPosition position) {
        switch (position) {
            case NECTAR:
                this.positionServo.setPosition(0.0);
                break;
            case POLLEN:
                this.positionServo.setPosition(1.0);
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