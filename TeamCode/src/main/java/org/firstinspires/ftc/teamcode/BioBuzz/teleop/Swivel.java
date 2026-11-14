package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.DcMotor;

public class Swivel {
    DcMotor swivelMotor;
    double targetPosition = 0;

    public void Init(DcMotor _swivelMotor) {
        this.swivelMotor = _swivelMotor;

        this.swivelMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        this.swivelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    private double GetCurrentPosition() {
        return this.swivelMotor.getCurrentPosition();
    }

    public void SetTargetPosition(double position) {
        this.targetPosition = position;
    }

    public void Update() {
        /*
        double currentPosition = this.GetCurrentPosition();
        double error = this.targetPosition - currentPosition;

        double kP = 0.01;
        double power = kP * error;

        power = Math.max(-1.0, Math.min(1.0, power));

        this.swivelMotor.setPower(power);
         */
    }

    public void Stop() {
        this.swivelMotor.setPower(0);
    }
}
