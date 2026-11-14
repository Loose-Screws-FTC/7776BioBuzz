package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.Servo;

public class Hood {
    private Servo angleServo;
    private Servo positionServo;
    private double targetAngle = 0;

    private double pollenCompression = 0.7;
    private double nectarCompression = 0.46;

    public void Init(Servo _angleServo, Servo _positionServo) {
        this.angleServo = _angleServo;
        this.positionServo = _positionServo;
    }

    public void SetAngle(double angle) {
        this.targetAngle = angle;
        this.angleServo.setPosition(angle);
    }

    public double GetTargetAngle() {
        return this.targetAngle;
    }

    public void SetCompressionRaw(double position) {
        this.positionServo.setPosition(position);
    }

    public void AdjustPollenCompression(double amount) {
        this.pollenCompression += amount;
    }

    public void AdjustNectarCompression(double amount) {
        this.nectarCompression += amount;
    }

    public void SetPosition(HoodPosition position) {
        switch (position) {
            case NECTAR:
                this.positionServo.setPosition(nectarCompression);
                break;
            case POLLEN:
                this.positionServo.setPosition(pollenCompression);
                break;
        }
    }

    public void Update() {
        Globals.telemetry.addData("target hood angle", GetTargetAngle());
        Globals.telemetry.addData("pollen compression", pollenCompression);
        Globals.telemetry.addData("nectar compression", nectarCompression);
    }

    public void Stop() {
        double angleServerPosition = this.angleServo.getPosition();
        double positionServoPosition = this.positionServo.getPosition();
        this.angleServo.setPosition(angleServerPosition);
        this.positionServo.setPosition(positionServoPosition);
    }
}