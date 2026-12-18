package org.firstinspires.ftc.teamcode.BioBuzz;

import android.graphics.Color;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

import java.util.Set;

@Config
public class IntakeRamp implements Component {
    public static double BaseFF = 0;
    public static double RotFF = 0.05;
    public static int RAMP_EXTEND_TICKS = 11500;
    public static int ENDPOINT_MARGIN_TICKS = 200;
    private CRServo servo;
    private DcMotor servoEncoder;
    private PIDFController servoController;

    public IntakeRamp(CRServo servo, DcMotor servoEncoder) {
        this.servo = servo;
        this.servoEncoder = servoEncoder;

        servoEncoder.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        servoEncoder.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        servoController = new PIDFController(
                -0.0001, 0, 0, 0,
                () -> this.servoEncoder.getCurrentPosition(),
                (double power) -> this.servo.setPower(power)
        );
    }

    public void SetPosition(double position) {
        this.servoController.SetTarget(position);
        this.servoController.F = BaseFF + (position / 8192) * RotFF;
    }

    public void Retract() {
        SetPosition(0);
    }

    public boolean IsAtEndpoint() {
        double position = this.servoEncoder.getCurrentPosition();
        double target = this.servoController.GetTarget();
        return Math.abs(position - target) < ENDPOINT_MARGIN_TICKS;
    }

    public void Extend() {
        SetPosition(RAMP_EXTEND_TICKS);
    }

    public void Start() {
        this.SetPosition(0);
    }

    public void Update() {
//        Globals.telemetry.addData("irf", this.servoController.F);
//        Globals.telemetry.addData("intake ramp", this.servoEncoder.getCurrentPosition());
//        Globals.packet.put("irf", this.servoController.F);
//        Globals.packet.put("irp", this.servoEncoder.getCurrentPosition());
        this.servoController.Update(Globals.dt);
    }
    
    public void Stop() {}
}
