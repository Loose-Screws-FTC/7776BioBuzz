package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

// We need:
// Driving
// The hood has two motors and two servers. The first servo adjests the angle of the hood, the second servo adjusts the position of the hood.
// Shooter motor 6k rpm
// Swivle motor
// Init the swivle to find the limit switch
// Can rotate 320deg from either direction of the limit switch
// Camera on hood (limelight)
// The thing to push the ball into the shooter, is a INFdeg servo, there's a limit switch to tell where we are, and an encoder
// Wheels that push balls into the pusher
// Color sensor, to look at the ball, to see if we have a small or big ball
// Intake motor that changes the entension of the intake, encoder to know how far out we are
// Intake is drivin by two INFdeg servos
// Odometry
// Two servos 360deg to lower a ramp to get balls out of the flower
// In theory: one servo for a flower hood, to make shooter the balls into the flower easier

@TeleOp(name = "Basic TeleOp", group = "Opmode")
public class Teleop0 extends OpMode {
    private Drive drive;
    private Intake intake;
    private Swivel swivel;
    private Hood hood;
    private Outtake outtake;
    private double LastLoopTime = 0.0;

    private Drive SetupDrive() {
        DcMotorEx fl = (DcMotorEx)hardwareMap.get(DcMotor.class, "fl");
        DcMotorEx fr = (DcMotorEx)hardwareMap.get(DcMotor.class, "fr");
        DcMotorEx bl = (DcMotorEx)hardwareMap.get(DcMotor.class, "bl");
        DcMotorEx br = (DcMotorEx)hardwareMap.get(DcMotor.class, "br");
        IMU imu = hardwareMap.get(IMU.class, "imu");
        imu.resetYaw();

        Drive drive = new Drive();
        drive.Init(fl, fr, bl, br, gamepad1, imu, true);
        return drive;
    }

    private Swivel SetupSwivel() {
        DcMotor swivelMotor = hardwareMap.get(DcMotor.class, "swivel");
        Swivel swivel = new Swivel();
        swivel.Init(swivelMotor);
        return swivel;
    }

    private Hood SetupHood() {
        Servo hoodPositionServo = hardwareMap.get(Servo.class, "hood");
        Servo hoodAngleServo = hardwareMap.get(Servo.class, "hoodAngle");
        Hood hood = new Hood();
        hood.Init(hoodAngleServo, hoodPositionServo);
        return hood;
    }

    private Intake SetupIntake() {
        CRServo intakeServo0 = hardwareMap.get(CRServo.class, "intake0");
        CRServo intakeServo1 = hardwareMap.get(CRServo.class, "intake1");
        Intake intake = new Intake();
        intake.Init(intakeServo0, intakeServo1);
        return intake;
    }

    private Outtake SetupOuttake() {
        DcMotor outtakeMotor = hardwareMap.get(DcMotor.class, "outtakeMotor");
        CRServo outtakeServo = hardwareMap.get(CRServo.class, "outtakeServo");
        Outtake outtake = new Outtake();
        outtake.Init(outtakeMotor, outtakeServo);
        return outtake;
    }

    // Called by the FTC framework when the op mode is initialized
    public void init() {
        this.LastLoopTime = System.currentTimeMillis();

        this.drive = this.SetupDrive();
//        this.swivel = this.SetupSwivel();
//        this.hood = this.SetupHood();
//        this.intake = this.SetupIntake();
        this.outtake = this.SetupOuttake();

        Globals.telemetry = telemetry;
        Globals.telemetry.addData("Status", "Initialized");
        Globals.telemetry.update();
    }

    // Called by the FTC framework when the op mode is started
    public void start() {
        // Nothing for now
    }

    // Called by the FTC framework when the op mode is looping
    public void loop() {
        double dt = (System.currentTimeMillis() - this.LastLoopTime) / 1000.0;
        this.LastLoopTime = System.currentTimeMillis();

        telemetry.addData("Delta Time", dt);

        this.drive.Loop(dt);
//        this.swivel.Loop();
//
//        if (gamepad1.dpad_up) {
//            this.hood.SetAngle(0.0);
//        } else if (gamepad1.dpad_down) {
//            this.hood.SetAngle(1.0);
//        }
//
//        if (gamepad1.dpad_left) {
//            this.hood.SetPosition(HoodPosition.NECTAR);
//        } else if (gamepad1.dpad_right) {
//            this.hood.SetPosition(HoodPosition.POLLEN);
//        }
//
//        if (gamepad1.a) {
//            this.swivel.SetTargetPosition(0);
//        } else if (gamepad1.b) {
//            this.swivel.SetTargetPosition(90);
//        } else if (gamepad1.x) {
//            this.swivel.SetTargetPosition(-90);
//        } else if (gamepad1.y) {
//            this.swivel.SetTargetPosition(180);
//        }
//
//        if (gamepad1.left_bumper) {
//            this.intake.SetSpeed(1.0);
//        } else if (gamepad1.right_bumper) {
//            this.intake.SetSpeed(-1.0);
//        } else {
//            this.intake.SetSpeed(0.0);
//        }

        this.outtake.SetMotorPower(gamepad1.left_trigger);
        if (gamepad1.a) {
            this.outtake.SetServoPower(-1);
        } else {
            this.outtake.SetServoPower(0);
        }

        telemetry.update();
    }

    // Called by the FTC framework when the op mode is stopped
    public void stop() {
        this.drive.Stop();
//        this.swivel.Stop();
//        this.intake.Stop();
        this.outtake.Stop();

        telemetry.addData("Status", "Stopped");
        telemetry.update();
    }
}
