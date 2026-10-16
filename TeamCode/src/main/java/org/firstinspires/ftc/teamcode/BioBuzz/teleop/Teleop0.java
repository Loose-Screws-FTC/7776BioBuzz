package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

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

@TeleOp(name = "Basic TeleOp", group = "Linear Opmode")
public class Teleop0 {
    private Drive drive;
    private Intake intake;
    private double LastLoopTime = 0.0;

    private Drive SetupDrive() {
        DcMotor fl = hardwareMap.get(DcMotor.class, "fl");
        DcMotor fr = hardwareMap.get(DcMotor.class, "fr");
        DcMotor bl = hardwareMap.get(DcMotor.class, "bl");
        DcMotor br = hardwareMap.get(DcMotor.class, "br");
        IMU imu = hardwareMap.get(IMU.class, "imu");

        Drive drive = new Drive();
        drive.Init(fl, fr, bl, br, gamepad1, imu, true);
        return drive;
    }

    private void SetupHood() {
        Servo hoodServo = hardwareMap.get(Servo.class, "hood");
    }

    // Called by the FTC framework when the op mode is initialized
    public void init() {
        this.LastLoopTime = System.currentTimeMillis();

        this.drive = this.SetupDrive();
    }

    // Called by the FTC framework when the op mode is started
    public void start() {
        // Nothing for now
    }

    // Called by the FTC framework when the op mode is looping
    public void loop() {
        double dt = (System.currentTimeMillis() - this.LastLoopTime) / 1000.0;
        this.LastLoopTime = System.currentTimeMillis();

        this.drive.Loop(dt);
    }

    // Called by the FTC framework when the op mode is stopped
    public void stop() {
        this.drive.Stop();
    }
}
