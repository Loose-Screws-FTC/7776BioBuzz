package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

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
    private boolean aLastPressed = false;
    private boolean yLastPressed = false;
    private Ball[] balls = new Ball[4];
    private boolean wantsToIntake = false;
    private Map<String, Boolean> debounces;

    double tempOuttakeSpeed = 0.25;

    // Called by the FTC framework when the op mode is initialized
    public void init() {
        this.LastLoopTime = System.currentTimeMillis();

        this.Setup(true);
    }

    // Called by the FTC framework when the op mode is started
    public void start() {
        // Nothing for now
    }

    // Called by the FTC framework when the op mode is looping
    public void loop() {
        double dt = (System.currentTimeMillis() - this.LastLoopTime) / 1000.0;
        this.LastLoopTime = System.currentTimeMillis();

        Globals.telemetry.addData("Delta Time", dt);

        if (gamepad1.left_trigger > 0.5) {
            this.outtake.SetMotorSpeed(tempOuttakeSpeed);
        } else {
            this.outtake.SetMotorSpeed(0);
        }
        if (gamepad1.a && !this.aLastPressed) {
            this.outtake.RunServoToPosition(this.outtake.GetServoTargetPosition() - 0.5);
        }
        this.outtake.RunServoToPosition(this.outtake.GetServoTargetPosition() + gamepad2.right_trigger * dt);
        this.outtake.RunServoToPosition(this.outtake.GetServoTargetPosition() - gamepad2.left_trigger * dt);
        if (gamepad1.y && !this.yLastPressed) {
            this.outtake.RunServoToPosition(this.outtake.GetServoTargetPosition() + 0.5);
        }
        this.aLastPressed = gamepad1.a;
        this.yLastPressed = gamepad1.y;

        if (gamepad1.right_bumper) {
            this.conveyor.SetPower(1);
        } else if (gamepad1.b) {
            this.conveyor.SetPower(-1);
        } else {
            this.conveyor.SetPower(0);
        }

        if (gamepad1.x) {
            this.intake.SetPower(1);
        } else if (gamepad1.left_bumper) {
            this.intake.SetPower(-1);
        } else {
            this.intake.SetPower(0);
        }

        if (gamepad1.dpad_up || gamepad2.a) {
            this.hood.SetPosition(HoodPosition.NECTAR);
        } else if (gamepad1.dpad_down || gamepad2.b) {
            this.hood.SetPosition(HoodPosition.POLLEN);
        }
        if (gamepad1.dpad_left) {
            this.hood.AdjustTilt(-0.3 * dt);
        } else if (gamepad1.dpad_right) {
            this.hood.AdjustTilt(0.3 * dt);
        }

        this.hood.AdjustPollenCompression(this.gamepad2.left_stick_y * dt);
        this.hood.AdjustNectarCompression(this.gamepad2.right_stick_y * dt);

        if (this.gamepad2.dpad_up) {
            tempOuttakeSpeed += dt * 0.2;
        } else if (this.gamepad2.dpad_down) {
            tempOuttakeSpeed -= dt * 0.2;
        }
        Globals.telemetry.addData("tempOuttakeSpeed", tempOuttakeSpeed);

        this.intake.TempSetIntakePower(-gamepad1.right_stick_y);

        Globals.telemetry.addData("Odometry X", this.odometry.GetPosition().GetX());
        Globals.telemetry.addData("Odometry Y", this.odometry.GetPosition().GetY());
        Globals.telemetry.addData("Odometry Yaw", this.odometry.GetYaw());

        this.Update(dt);
    }

    private void WaitOnNewThread(int waitTimeMillis, Runnable callback) {
        Thread thread = new Thread(() -> {
            try {
                Thread.sleep(waitTimeMillis);
                callback.run();
            } catch (Exception e) {
                System.out.println("Error in WaitOnNewThread: " + e.getMessage());
            }
        });
        thread.start();
    }

    private void CycleBallsForwards() {
        if (this.debounces.getOrDefault("CycleBallsForwards", false)) return;

        this.debounces.put("CycleBallsForwards", true);

        this.conveyor.SetPower(1);
        this.intake.SetPower(1);

        this.WaitOnNewThread(200, () -> {
            this.intake.SetPower(0);
        });

        this.WaitOnNewThread(1000, () -> {
            this.conveyor.SetPower(-1);

            // Move the balls forwards in the array
            Ball lastBall = this.balls[3];
            for (int i = 3; i > 0; i--) {
                this.balls[i].MoveForwards();
                this.balls[i] = this.balls[i - 1];
            }
            this.balls[0] = lastBall;
            lastBall.SetPosition(BallPosition.NONE);
            lastBall.SetType(BallType.NONE);

            this.WaitOnNewThread(100, () -> {
                this.conveyor.SetPower(0);

                this.debounces.put("CycleBallsForwards", false);
            });
        });
    }

    private void UpdateIntake() {
        if (this.balls[0].GetPosition() != BallPosition.NONE) return;

        if (this.wantsToIntake) {
            this.intake.SetPower(1);
        }
    }

    // Called by the FTC framework when the op mode is stopped
    public void stop() {
        this.drive.Stop();
//        this.swivel.Stop();
        this.hood.Stop();
        this.intake.Stop();
        this.outtake.Stop();
        this.conveyor.Stop();

        Globals.telemetry.addData("Status", "Stopped");
        Globals.telemetry.update();
    }
}
