package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

public abstract class BioBuzzOpmode extends OpMode {
    protected Drive drive;
    protected Intake intake;
    protected Hood hood;
    protected Conveyor conveyor;
    protected Outtake outtake;
    protected Odometry odometry;
    protected double LastLoopTime = 0.0;
    private Swivel swivel;

    protected void Setup() {
        this.drive = this.SetupDrive();
//        this.swivel = this.SetupSwivel();
        this.hood = this.SetupHood();
        this.intake = this.SetupIntake();
        this.outtake = this.SetupOuttake();
        this.conveyor = this.SetupConveyor();
        this.odometry = this.SetupOdometry();

        Globals.telemetry = telemetry;
        Globals.telemetry.addData("Status", "Initialized");
        Globals.telemetry.update();
    }

    protected Drive SetupDrive() {
        DcMotorEx fl = (DcMotorEx) hardwareMap.get(DcMotor.class, "fl");
        DcMotorEx fr = (DcMotorEx) hardwareMap.get(DcMotor.class, "fr");
        DcMotorEx bl = (DcMotorEx) hardwareMap.get(DcMotor.class, "bl");
        DcMotorEx br = (DcMotorEx) hardwareMap.get(DcMotor.class, "br");
        IMU imu = hardwareMap.get(IMU.class, "imu");
        imu.resetYaw();

        Drive drive = new Drive();
        drive.Init(fl, fr, bl, br, gamepad1, imu, true);
        return drive;
    }

    protected Swivel SetupSwivel() {
        DcMotor swivelMotor = hardwareMap.get(DcMotor.class, "swivel");
        Swivel swivel = new Swivel();
        swivel.Init(swivelMotor);
        return swivel;
    }

    protected Hood SetupHood() {
        Servo hoodPositionServo = hardwareMap.get(Servo.class, "hood");
        Servo hoodAngleServo = hardwareMap.get(Servo.class, "hoodAngle");
        Hood hood = new Hood();
        hood.Init(hoodAngleServo, hoodPositionServo);
        return hood;
    }

    protected Intake SetupIntake() {
        DcMotorEx intakeMotor = (DcMotorEx) hardwareMap.get(DcMotor.class, "im");
        CRServo intakeServo0 = hardwareMap.get(CRServo.class, "intake0");
        CRServo intakeServo1 = hardwareMap.get(CRServo.class, "intake1");
        Intake intake = new Intake();
        intake.Init(intakeMotor, intakeServo0, intakeServo1);
        return intake;
    }

    protected Outtake SetupOuttake() {
        DcMotor outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");
        CRServo outtakeServo = hardwareMap.get(CRServo.class, "outtakeServo");
        DcMotor outtakeServoEncoder = hardwareMap.get(DcMotor.class, "fr");
        Outtake outtake = new Outtake();
        outtake.Init(outtakeMotor, outtakeServo, outtakeServoEncoder, telemetry);
        return outtake;
    }

    protected Conveyor SetupConveyor() {
        DcMotor conveyorMotor = hardwareMap.get(DcMotor.class, "conveyorMotor");
        Conveyor conveyor = new Conveyor();
        conveyor.Init(conveyorMotor);
        return conveyor;
    }

    protected Odometry SetupOdometry() {
        DcMotor pod0 = hardwareMap.get(DcMotor.class, "fl");
        DcMotor pod1 = hardwareMap.get(DcMotor.class, "br");
        IMU imu = hardwareMap.get(IMU.class, "imu");
        Odometry odometry = new Odometry();
        odometry.Init(pod0, pod1, imu);
        return odometry;
    }

    public void Update(double dt) {
        this.drive.Update(dt);
        this.outtake.Update();
        this.odometry.Update();
        this.hood.Update();
        this.conveyor.Update();
        this.intake.Update();
//        this.swivel.Update();
        Globals.telemetry.update();
    }
}
