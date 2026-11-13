package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.CRServo;

public class Intake {
    private CRServo intakeServo0; // Super speed servo, 360deg
    private CRServo intakeServo1;

    public void Init(CRServo _intakeServo0, CRServo _intakeServo1) {
        this.intakeServo0 = _intakeServo0;
        this.intakeServo1 = _intakeServo1;
    }

    public void SetPower(double power) {
        this.intakeServo0.setPower(-power);
        this.intakeServo1.setPower(power);
    }

    public void Stop() {
        this.intakeServo0.setPower(0);
        this.intakeServo1.setPower(0);
    }
}
