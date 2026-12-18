package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.Servo;

@Config
public class Hood implements Component {
    private static final double MIN_TILT = 0.34;
    private static final double MAX_TILT = 0.75;

    private Servo tiltServo;
    private Servo compressionServo;
    private double targetTilt = MIN_TILT;

    public static double pollenCompression = 0.35;
    public static double nectarCompression = 0.7;
    private HoodPosition position = HoodPosition.POLLEN;


    public void Init(Servo tiltServo, Servo compressionServo) {
        this.tiltServo = tiltServo;
        this.compressionServo = compressionServo;
    }

    public void AdjustTilt(double amount) {
        this.SetTilt(this.targetTilt + amount);
    }

    public void SetTilt(double tilt) {
        this.targetTilt = Math.min(Math.max(tilt, MIN_TILT), MAX_TILT);
    }

    // currently a stub, could be a heuristic
    public boolean IsActuating() {
        return false;
    }

    public double GetTilt() {
        return this.targetTilt;
    }

    public HoodPosition GetPosition() {
        return this.position;
    }

    public void SetCompressionRaw(double position) {
        this.compressionServo.setPosition(position);
    }

    public void AdjustPollenCompression(double amount) {
        pollenCompression += amount;
    }

    public void AdjustNectarCompression(double amount) {
        nectarCompression += amount;
    }

    public void SetPosition(HoodPosition position) {
        this.position = position;
    }

    public void Start() {}

    public void Update() {
        switch (position) {
            case NECTAR:
                this.compressionServo.setPosition(nectarCompression);
                break;
            case POLLEN:
                this.compressionServo.setPosition(pollenCompression);
                break;
        }

        this.tiltServo.setPosition(targetTilt);
//        Globals.telemetry.addData("target hood angle", GetTilt());
//        Globals.telemetry.addData("pollen compression", pollenCompression);
//        Globals.telemetry.addData("nectar compression", nectarCompression);
    }

    public void Stop() {}
}