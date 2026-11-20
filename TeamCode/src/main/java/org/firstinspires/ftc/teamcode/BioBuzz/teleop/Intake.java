package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class Intake {
    private DcMotorEx intakeMotor;
    private CRServo intakeServo0; // Super speed servo, 360deg
    private CRServo intakeServo1;

    public void Init(DcMotorEx intakeMotor, CRServo _intakeServo0, CRServo _intakeServo1) {
        this.intakeMotor = intakeMotor;
        this.intakeServo0 = _intakeServo0;
        this.intakeServo1 = _intakeServo1;

        this.intakeMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
    }

    public void SetPower(double power) {
        this.intakeServo0.setPower(-power);
        this.intakeServo1.setPower(power);
    }

    public void TempSetIntakePower(double power) {
        this.intakeMotor.setPower(power);
    }

    public void Update() {
        Globals.telemetry.addData("intakePosition", this.intakeMotor.getCurrentPosition());
    }

    public void Stop() {
        this.intakeServo0.setPower(0);
        this.intakeServo1.setPower(0);
    }
}
