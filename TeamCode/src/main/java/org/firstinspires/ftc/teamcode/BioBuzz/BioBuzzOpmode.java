package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Config
public abstract class BioBuzzOpmode extends OpMode {
    public static double defaultYaw = 180;

    public List<LynxModule> allHubs = Collections.emptyList();

    public OngoingSteps ongoing;

    public Drive drive;
    public Intake intake;
    public Hood hood;
    public Conveyor conveyor;
    public Outtake outtake;
    public Odometry odometry;
    public Swivel swivel;
    public Limelight limelight;
    public BallSensors ballSensors;
    public IntakeRamp ramp;
    public Lifter lifter;

    public TargetingHandler targeting;
    public TransferHandler transfer;

    public Sonar sonar;

    List<Component> components;

    protected double LastLoopTime = 0.0;

    protected void Setup(OpmodeType type) {
        Globals.opmodeType = type;
        if (Globals.pose == null) {
            Globals.pose = new Pose3D(new Position(),
                    Utils.YawAngles(Math.toRadians(defaultYaw)));
        }
        Globals.opmode = this;
        Globals.telemetry = telemetry;
        Globals.telemetry.addData("Status", "Initialized");
        Globals.telemetry.update();
        Globals.packet = new TelemetryPacket();
        Globals.voltageSensor = hardwareMap.get(VoltageSensor.class, "Control Hub");
        Globals.now = 0;
        Globals.dt = 0;

        this.InitPreloads();

        this.allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : this.allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        this.ongoing = new OngoingSteps();
        this.drive = this.SetupDrive();
        this.swivel = this.SetupSwivel();
        this.hood = this.SetupHood();
        this.intake = this.SetupIntake();
        this.outtake = this.SetupOuttake();
        this.conveyor = this.SetupConveyor();
        this.odometry = this.SetupOdometry();
        this.limelight = this.SetupLimelight();
        this.ballSensors = this.SetupBallSensors();
        this.ramp = this.SetupIntakeRamp();
        this.lifter = this.SetupLifter();
        this.targeting = new TargetingHandler(limelight, outtake, lifter, hood, swivel, drive);
        this.transfer = new TransferHandler(ballSensors, conveyor, intake, lifter, ramp);
        this.sonar = this.SetupSonar();
        this.components = new ArrayList<>();
        this.components.add(odometry);
        this.components.add(ongoing);
        this.components.add(targeting);
        this.components.add(transfer);
        this.components.add(drive);
        this.components.add(swivel);
        this.components.add(hood);
        this.components.add(intake);
        this.components.add(outtake);
        this.components.add(conveyor);
        this.components.add(limelight);
        this.components.add(ballSensors);
        this.components.add(ramp);
        this.components.add(lifter);
    }

    protected void InitPreloads() {
        Inventory.Clear();
//        Inventory.StartBall = BallType.POLLEN;
//        Inventory.OuttakeBalls.clear();
//        Inventory.OuttakeBalls.add(BallType.POLLEN);
//        Inventory.EndBall = BallType.POLLEN;
//        Inventory.TransferCount = 4;
    }

    protected Sonar SetupSonar() {
        Sonar sonar = new Sonar();
        AnalogInput sensor = hardwareMap.get(AnalogInput.class, "sonar");
        sonar.Setup(sensor);
        return sonar;
    }

    protected Lifter SetupLifter() {
        Servo leftServo = hardwareMap.tryGet(Servo.class, "llifter");
        Servo rightServo = hardwareMap.tryGet(Servo.class, "rlifter");
        return new Lifter(leftServo, rightServo);
    }

    protected IntakeRamp SetupIntakeRamp() {
        CRServo rampServo = hardwareMap.tryGet(CRServo.class, "ramp");
        DcMotor rampServoEncoder = hardwareMap.get(DcMotor.class, "fl");
        return new IntakeRamp(rampServo, rampServoEncoder);
    }

    protected BallSensors SetupBallSensors() {
        DistanceSensor sensor0 = hardwareMap.tryGet(DistanceSensor.class, "intakecolor");
        NormalizedColorSensor sensor1 = hardwareMap.tryGet(NormalizedColorSensor.class, "startcolor");
        NormalizedColorSensor sensor2 = hardwareMap.tryGet(NormalizedColorSensor.class, "endcolor");
        BallSensors ballSensors = new BallSensors();
        ballSensors.RegisterSensor(SensorPosition.INTAKE,
                new BallDistanceSensor(sensor0));
        ballSensors.RegisterSensor(SensorPosition.CONVEYOR_START,
                new BallColorSensor(sensor1, BallColorSensor.DetectType.NEAR));
        ballSensors.RegisterSensor(SensorPosition.CONVEYOR_END,
                new BallColorSensor(sensor2, BallColorSensor.DetectType.FAR));
        return ballSensors;
    }

    protected Limelight SetupLimelight() {
        Limelight3A camera = hardwareMap.tryGet(Limelight3A.class, "limelight");
        Limelight limelight = new Limelight();
        limelight.Setup(camera);
        return limelight;
    }

    protected Drive SetupDrive() {
        DcMotorEx fl = (DcMotorEx) hardwareMap.get(DcMotor.class, "fl");
        DcMotorEx fr = (DcMotorEx) hardwareMap.get(DcMotor.class, "fr");
        DcMotorEx bl = (DcMotorEx) hardwareMap.get(DcMotor.class, "bl");
        DcMotorEx br = (DcMotorEx) hardwareMap.get(DcMotor.class, "br");
        IMU imu = hardwareMap.get(IMU.class, "imu");
        imu.resetYaw();

        Drive drive = new Drive();
        drive.Init(fl, fr, bl, br, gamepad1, imu);
        return drive;
    }

    protected Swivel SetupSwivel() {
        DcMotorEx swivelMotor = (DcMotorEx) hardwareMap.get(DcMotor.class, "turret");
        Swivel swivel = new Swivel();
        swivel.Init(swivelMotor);
        return swivel;
    }

    protected Hood SetupHood() {
        Servo compressionServo = hardwareMap.get(Servo.class, "cam");
        Servo hoodAngleServo = hardwareMap.get(Servo.class, "tilt");
        Hood hood = new Hood();
        hood.Init(hoodAngleServo, compressionServo);
        return hood;
    }

    protected Intake SetupIntake() {
        DcMotorEx intakeMotor = (DcMotorEx) hardwareMap.get(DcMotor.class, "reacher");
        CRServo intakeServo0 = hardwareMap.get(CRServo.class, "intakel");
        CRServo intakeServo1 = hardwareMap.get(CRServo.class, "intaker");
        Intake intake = new Intake();
        intake.Init(intakeMotor, intakeServo0, intakeServo1);
        return intake;
    }

    protected Outtake SetupOuttake() {
        DcMotorEx outtakeMotor = (DcMotorEx) hardwareMap.get(DcMotor.class, "shooter");
        Outtake outtake = new Outtake();
        outtake.Init(outtakeMotor);
        return outtake;
    }

    protected Conveyor SetupConveyor() {
        DcMotor conveyorMotor = hardwareMap.get(DcMotor.class, "conveyor");
        Conveyor conveyor = new Conveyor();
        conveyor.Init(conveyorMotor);
        return conveyor;
    }

    protected Odometry SetupOdometry() {
        DcMotor pod0 = hardwareMap.get(DcMotor.class, "fr");
        DcMotor pod1 = hardwareMap.get(DcMotor.class, "br");
        IMU imu = hardwareMap.get(IMU.class, "imu");
        Odometry odometry = new Odometry();
        odometry.Init(pod0, pod1, imu);
        odometry.SetYawOffset(Globals.getYaw());
        return odometry;
    }

    public void Start() {
        Globals.now = getRuntime();

        for (LynxModule hub : this.allHubs) {
            hub.clearBulkCache();
        }

        for (Component component : this.components) {
            component.Start();
        }

        this.Update();
    }

    public void Update() {
        Globals.now = getRuntime();
        Globals.dt = Globals.now - this.LastLoopTime;
        this.LastLoopTime = Globals.now;

        for (LynxModule hub : this.allHubs) {
            hub.clearBulkCache();
        }

        for (Component component : this.components) {
            component.Update();
        }

        Globals.telemetry.update();

        double x = Globals.pose.getPosition().x;
        double y = Globals.pose.getPosition().y;
        Globals.packet.put("x", x);
        Globals.packet.put("y", y);
        double yaw = Globals.getYaw();
        Globals.packet.put("yaw", yaw);
        Globals.packet.fieldOverlay()
                .setFill("blue")
                .fillCircle(x / 25.4, y / 25.4, 1)
                .setStroke("blue")
                .strokeLine(x / 25.4, y / 25.4,
                        x / 25.4 + Math.cos(yaw) * 3,
                        y / 25.4 + Math.sin(yaw) * 3);
        FtcDashboard.getInstance().sendTelemetryPacket(Globals.packet);
        Globals.packet = new TelemetryPacket();
    }

    public void Stop() {
        for (Component component : this.components) {
            component.Stop();
        }

        Globals.telemetry.addData("Status", "Stopped");
        Globals.telemetry.update();
    }
}
