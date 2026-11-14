package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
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

@Autonomous(name = "Dumb Auto", group = "Opmode")
public class DumbAuto extends BioBuzzOpmode {
    private Drive drive;
    private Intake intake;
    private Swivel swivel;
    private Hood hood;
    private Conveyor conveyor;
    private Outtake outtake;
    private Odometry odometry;
    private double LastLoopTime = 0.0;
    private double startTime = 0.0;

    // Called by the FTC framework when the op mode is initialized
    public void init() {
        this.LastLoopTime = getRuntime();

        this.Setup();
    }

    // Called by the FTC framework when the op mode is started
    public void start() {
        this.startTime = getRuntime();
    }

    // Called by the FTC framework when the op mode is looping
    public void loop() {
        double timeNow = getRuntime();
        double dt = (timeNow - this.LastLoopTime) / 1000.0;
        this.LastLoopTime = timeNow;
        double loopRunTime = timeNow - this.startTime;

        Globals.telemetry.addData("Delta Time", dt);

        this.drive.Loop(dt);
        this.outtake.Loop();
        this.odometry.Loop();

        if (loopRunTime < 1) {
            this.drive.DriveFieldSpace(0, 1, 0);
        } else if (loopRunTime < 2) {
            this.drive.DriveFieldSpace(1, 0, 0);
        }else {
            this.drive.DriveFieldSpace(0, 0, 0);
        }

        Globals.telemetry.addData("Odometry X", this.odometry.GetPosition().GetX());
        Globals.telemetry.addData("Odometry Y", this.odometry.GetPosition().GetY());
        Globals.telemetry.addData("Odometry Yaw", this.odometry.GetYaw());

        Globals.telemetry.update();
    }

    // Called by the FTC framework when the op mode is stopped
    public void stop() {
        this.drive.Stop();
//        this.swivel.Stop();
//        this.intake.Stop();
        this.outtake.Stop();
        this.conveyor.Stop();

        Globals.telemetry.addData("Status", "Stopped");
        Globals.telemetry.update();
    }
}
