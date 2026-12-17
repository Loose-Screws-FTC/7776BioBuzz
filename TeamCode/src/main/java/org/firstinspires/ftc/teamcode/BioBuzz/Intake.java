package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.configuration.ConfigurationType;
import com.qualcomm.robotcore.hardware.configuration.typecontainers.MotorConfigurationType;

public class Intake implements Component {
    private static final double MIN_INTAKE_POSITION = 0;
    private static final double MAX_INTAKE_POSITION = 570;

    private DcMotorEx intakeMotor;
    private CRServo intakeServo0; // Super speed servo, 360deg
    private CRServo intakeServo1;

    private double targetPosition = 0;
    private double intakePower = 0;

    public void Init(DcMotorEx intakeMotor, CRServo _intakeServo0, CRServo _intakeServo1) {
        this.intakeMotor = intakeMotor;
        this.intakeServo0 = _intakeServo0;
        this.intakeServo1 = _intakeServo1;

        this.intakeMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        this.intakeMotor.setTargetPosition(0);
        this.intakeMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public void SetPower(double newPower) {
        if (Math.abs(newPower) > Math.abs(intakePower)) {
            intakePower = newPower;
        }
    }

    public void AdjustTargetPosition(double amount) {
        targetPosition += amount;
        targetPosition = Math.min(
                Math.max(targetPosition, MIN_INTAKE_POSITION),
                MAX_INTAKE_POSITION
        );
    }

    public double IntakeEndLimitDistance() {
        return Math.abs(MAX_INTAKE_POSITION - this.intakeMotor.getCurrentPosition());
    }
    public double IntakeStartLimitDistance() {
        return Math.abs(MIN_INTAKE_POSITION - this.intakeMotor.getCurrentPosition());
    }

    private void UpdateIntakeSlidePower() {
        double limitDistance;
        if (this.intakeMotor.getTargetPosition() < this.intakeMotor.getCurrentPosition()) {
            limitDistance = IntakeStartLimitDistance();
        } else {
            limitDistance = IntakeEndLimitDistance();
        }
        double power = Math.min(limitDistance / 50 + 0.5, 1);
        this.intakeMotor.setPower(power);
    }

    public void Start() {}

    public void Update() {
        UpdateIntakeSlidePower();
        this.intakeMotor.setTargetPosition((int)this.targetPosition);
        Globals.telemetry.addData("targetintake", this.targetPosition);
        Globals.telemetry.addData("intakePosition", this.intakeMotor.getCurrentPosition());

        this.intakeServo0.setPower(-intakePower);
        this.intakeServo1.setPower(intakePower);
        intakePower = 0;
    }

    public void Stop() {
        this.intakeServo0.setPower(0);
        this.intakeServo1.setPower(0);
    }
}
