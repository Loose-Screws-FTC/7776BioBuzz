package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class Outtake {
    private static final double RPMToPPS = 28.0 / 60.0;
    // complete guess
    private static final double powerPerRPM = 0.1 / 6000.0;
    private static final double basePower = 0.025;
    private DcMotorEx motor;

    private double motorP;
    private double motorI;
    private double motorD;
    private double motorF;

    // in half turns
    private int lifterCycles = 0;
    // in (-1, 1), as a fraction of a rotation
    private double lifterOffset = 0;

    private double targetRPM = 0;

    public void Init(DcMotorEx motor) {
        this.motor = motor;

        this.motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        this.motor.setPower(1);
        this.motor.setVelocity(0);
    }

    public double GetOuttakeRPM() {
        return this.motor.getVelocity() / RPMToPPS;
    }

    public double GetTargetRPM() {
        return this.targetRPM;
    }

    public void SetOuttakeRPM(double RPM) {
        targetRPM = RPM;
        if (RPM == 0) {
            this.motor.setMotorDisable();
            return;
        } else if (!this.motor.isMotorEnabled()) {
            this.motor.setMotorEnable();
        }
        motorP = 15;
        motorI = 0;
        motorD = 0;
        motorF = 0; // RPM * powerPerRPM + basePower;
        this.motor.setVelocity(RPM * RPMToPPS);
    }

    public void AddLifterCycles(int cycles) {
        this.lifterCycles += cycles;
        this.lifterOffset = 0;
    }

    public void SetLifterOffset(double offset) {
        this.lifterOffset = offset;
    }

    public void Update(double dt) {
        double voltageMultiplier = 12.0 / Globals.voltageSensor.getVoltage();
        Globals.telemetry.addData("voltageMultiplier", voltageMultiplier);
//        this.motor.setVelocityPIDFCoefficients(
//            motorP * voltageMultiplier, motorI * voltageMultiplier,
//            motorD * voltageMultiplier, motorF * voltageMultiplier
//        );
    }

    public void Stop() {
        this.motor.setPower(0);
    }
}
