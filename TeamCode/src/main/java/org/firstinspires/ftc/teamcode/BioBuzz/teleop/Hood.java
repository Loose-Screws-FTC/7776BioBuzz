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

    public void SetPosition(double position) {
        this.positionServo.setPosition(position);
    }
}