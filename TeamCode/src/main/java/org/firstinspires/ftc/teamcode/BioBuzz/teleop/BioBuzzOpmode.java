package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ColorSensor;

public abstract class BioBuzzOpmode extends OpMode {
    public Drive drive;
    public Intake intake;
    public Hood hood;
    public Conveyor conveyor;
    public Outtake outtake;
    public Odometry odometry;
    public Swivel swivel;
    public Limelight limelight;
    public ColorSensors colorSensors;
    protected double LastLoopTime = 0.0;

    protected void Setup(boolean teleop) {
        this.drive = this.SetupDrive(teleop);
//        this.swivel = this.SetupSwivel();
        this.hood = this.SetupHood();
        this.intake = this.SetupIntake();
        this.outtake = this.SetupOuttake(this.hood);
        this.conveyor = this.SetupConveyor();
        this.odometry = this.SetupOdometry();
        this.limelight = this.SetupLimelight();
        this.colorSensors = this.SetupColorSensors();
        Globals.telemetry = telemetry;
        Globals.telemetry.addData("Status", "Initialized");
        Globals.telemetry.update();
    }

    protected ColorSensors SetupColorSensors() {
        ColorSensor sensor0 = hardwareMap.get(ColorSensor.class, "color0");
        ColorSensor sensor1 = hardwareMap.get(ColorSensor.class, "color1");
        ColorSensor sensor2 = hardwareMap.get(ColorSensor.class, "color2");
        ColorSensors colorSensors = new ColorSensors();
        colorSensors.Init(sensor0, sensor1, sensor2);
        return colorSensors;
    }

    protected Limelight SetupLimelight() {
        Limelight3A camera = hardwareMap.get(Limelight3A.class, "limelight");
        Limelight limelight = new Limelight();
        limelight.Setup(camera);
        return limelight;
    }

    protected Drive SetupDrive(boolean teleop) {
        DcMotorEx fl = (DcMotorEx) hardwareMap.get(DcMotor.class, "fl");
        DcMotorEx fr = (DcMotorEx) hardwareMap.get(DcMotor.class, "fr");
        DcMotorEx bl = (DcMotorEx) hardwareMap.get(DcMotor.class, "bl");
        DcMotorEx br = (DcMotorEx) hardwareMap.get(DcMotor.class, "br");
        IMU imu = hardwareMap.get(IMU.class, "imu");
        imu.resetYaw();

        Drive drive = new Drive();
        drive.Init(fl, fr, bl, br, gamepad1, imu, teleop);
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

    protected Outtake SetupOuttake(Hood hood) {
        DcMotorEx outtakeMotor = (DcMotorEx) hardwareMap.get(DcMotor.class, "outtakeMotor");
        CRServo outtakeServo = hardwareMap.get(CRServo.class, "outtakeServo");
        DcMotor outtakeServoEncoder = hardwareMap.get(DcMotor.class, "fr");
        Outtake outtake = new Outtake();
        outtake.Init(outtakeMotor, outtakeServo, outtakeServoEncoder, telemetry, hood);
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
        this.colorSensors.Update();
//        this.swivel.Update();
        Globals.telemetry.update();
    }
}
