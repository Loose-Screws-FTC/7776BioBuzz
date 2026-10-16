package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

public class Intake {
    private Servo intakeServo0; // Super speed servo, 360deg
    private Servo intakeServo1;

    public void Init(Servo _intakeServo0, Servo _intakeServo1) {
        this.intakeServo0 = _intakeServo0;
        this.intakeServo1 = _intakeServo1;
    }

    public void SetSpeed(double speed) {
        this.intakeServo0.setPower(speed);
        this.intakeServo1.setPower(-speed); // Assuming the second servo needs to run in the opposite direction
    }
}
