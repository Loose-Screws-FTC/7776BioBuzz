package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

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

@TeleOp(name = "ATeleop", group = "Opmode")
public class ATeleop extends BioBuzzOpmode {
    private boolean multifire = false;

    // Called by the FTC framework when the op mode is initialized
    public void init() {
        Globals.gamepad1 = gamepad1;
        Globals.gamepad2 = gamepad2;

        this.Setup(OpmodeType.TELEOP);
    }

    // Called by the FTC framework when the op mode is started
    public void start() {
        this.Start();
    }

    // Called by the FTC framework when the op mode is looping
    public void loop() {
        double dt = Globals.dt;
        Globals.telemetry.addData("Delta Time", dt);

        this.targeting.SetPreparingToFire(gamepad1.left_trigger > 0.5 || multifire);
        if (gamepad1.yWasPressed()) {
            this.lifter.SetPosition(Lifter.Position.HIGH);
            Inventory.RemoveOuttakeBall();
        }
        if (gamepad1.b || multifire) {
            this.targeting.RequestFire();
        }
//        this.outtake.AddLifterOffset(gamepad2.right_trigger * dt);
//        this.outtake.AddLifterOffset(-gamepad2.left_trigger * dt);
        if (gamepad1.aWasPressed()) {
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

//        this.hood.AdjustPollenCompression(gamepad2.left_stick_y * dt);
//        this.hood.AdjustNectarCompression(gamepad2.ri
//        ght_stick_y * dt);

        this.intake.AdjustTargetPosition(gamepad1.right_stick_y * dt * -2000);

//        Globals.telemetry.addData("Odometry X", this.odometry.GetPosition().GetX());
//        Globals.telemetry.addData("Odometry Y", this.odometry.GetPosition().GetY());
//        Globals.telemetry.addData("Odometry Yaw", this.odometry.GetYaw());

        Globals.packet.put("Sonar dist", this.sonar.GetDistance());

        if (gamepad1.guide) {
            multifire = true;
        }

        if (multifire && Inventory.TransferCount == 0) {
            multifire = false;
        }

//        if (gamepad2.dpadUpWasPressed()) {
//            Odometry.yawOffset += Math.toRadians(90);
//        } else if (gamepad2.dpadDownWasPressed()) {
//            Odometry.yawOffset -= Math.toRadians(90);
//        }

        Odometry.yawOffset += gamepad2.right_stick_x * dt;

//        if (gamepad2.dpadLeftWasPressed()) {
//            Globals.driverRotation -= Math.toRadians(90);
//        } else if (gamepad2.dpadRightWasPressed()) {
//            Globals.driverRotation += Math.toRadians(90);
//        }

        if (gamepad2.dpad_left) {
            this.conveyor.SetPower(-1);
        } else if (gamepad2.dpad_right) {
            this.conveyor.SetPower(1);
        }

        boolean clearPose = false;
        if (gamepad2.dpadRightWasPressed()) {
            this.swivel.SetTargetAngle(this.swivel.GetTargetAngle()
                    + Math.toRadians(90));
        } else if (gamepad2.dpadLeftWasPressed()) {
            this.swivel.SetTargetAngle(this.swivel.GetTargetAngle()
                    - Math.toRadians(90));
        }
        if (gamepad2.left_stick_x != 0) {
            clearPose = true;
        }
        this.swivel.SetTargetAngle(gamepad2.left_stick_x * 2 * dt + this.swivel.GetTargetAngle());
        if (clearPose) {
            Globals.pose = new Pose3D(
                    Utils.Pos2D(0, 0),
                    Utils.YawAngles(Math.toRadians(Globals.getYaw()))
            );
        }

        this.Update();
    }

    // Called by the FTC framework when the op mode is stopped
    public void stop() {
        this.Stop();
    }
}
