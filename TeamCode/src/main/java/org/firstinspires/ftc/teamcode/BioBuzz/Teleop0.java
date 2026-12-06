package org.firstinspires.ftc.teamcode.BioBuzz;

import android.app.Activity;
import android.view.View;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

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
public class Teleop0 extends BioBuzzOpmode {

    // Called by the FTC framework when the op mode is initialized
    public void init() {
        Globals.gamepad1 = gamepad1;
        Globals.gamepad2 = gamepad2;

        this.Setup(true);
    }

    // Called by the FTC framework when the op mode is started
    public void start() {
        this.Update();
    }

    // Called by the FTC framework when the op mode is looping
    public void loop() {
        double dt = Globals.dt;
        Globals.telemetry.addData("Delta Time", dt);

        this.targeting.SetPreparingToFire(gamepad1.left_trigger > 0.5);
        if (gamepad1.aWasPressed()) {
            this.lifter.SetPosition(Lifter.Position.HIGH);
        }
        if (gamepad1.b) {
            this.targeting.RequestFire();
        }
//        this.outtake.AddLifterOffset(gamepad2.right_trigger * dt);
//        this.outtake.AddLifterOffset(-gamepad2.left_trigger * dt);
        if (gamepad1.yWasPressed()) {
            this.lifter.SetPosition(Lifter.Position.LOW);
        }

//        if (gamepad1.right_bumper) {
//            this.conveyor.SetPower(1);
//        } else if (gamepad1.b) {
//            this.conveyor.SetPower(-1);
//        } else {
//            this.conveyor.SetPower(0);
//        }

        if (gamepad1.x) {
            this.intake.SetPower(1);
        } else if (gamepad1.left_bumper) {
            this.intake.SetPower(-1);
        } else {
            this.intake.SetPower(0);
        }

        if (gamepad1.dpad_left) {
            this.hood.AdjustTilt(-0.3 * dt);
        } else if (gamepad1.dpad_right) {
            this.hood.AdjustTilt(0.3 * dt);
        }

        if (gamepad1.dpad_up) {
            this.ramp.Extend();
        } else if (gamepad1.dpad_down) {
            this.ramp.Retract();
        }

        this.hood.AdjustPollenCompression(this.gamepad2.left_stick_y * dt);
        this.hood.AdjustNectarCompression(this.gamepad2.right_stick_y * dt);

        this.intake.AdjustTargetPosition(gamepad1.right_stick_y * dt * -2000);

//        Globals.telemetry.addData("Odometry X", this.odometry.GetPosition().GetX());
//        Globals.telemetry.addData("Odometry Y", this.odometry.GetPosition().GetY());
//        Globals.telemetry.addData("Odometry Yaw", this.odometry.GetYaw());

        Globals.telemetry.addData("Sonar dist", this.sonar.GetDistance());

        this.Update();
    }

    // Called by the FTC framework when the op mode is stopped
    public void stop() {
        this.drive.Stop();
        this.swivel.Stop();
        this.hood.Stop();
        this.intake.Stop();
        this.outtake.Stop();
        this.conveyor.Stop();
        this.ramp.Stop();

        Globals.telemetry.addData("Status", "Stopped");
        Globals.telemetry.update();
    }
}
