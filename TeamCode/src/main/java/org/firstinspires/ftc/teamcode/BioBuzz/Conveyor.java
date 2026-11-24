package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.DcMotor;

public class Conveyor {
    private DcMotor motor;

    public void Init(DcMotor _motor) {
        this.motor = _motor;
    }

    public void SetPower(double power) {
        this.motor.setPower(power);
    }

    public void Update() {}

    public void Stop() {

    }
}
