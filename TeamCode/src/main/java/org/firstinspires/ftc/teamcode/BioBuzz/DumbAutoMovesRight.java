package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Dumb Auto Moves Right", group = "Opmode")
public class DumbAutoMovesRight extends BioBuzzOpmode {
    private double LastLoopTime = 0.0;
    private double startTime = 0.0;

    // Called by the FTC framework when the op mode is initialized
    public void init() {
        this.LastLoopTime = getRuntime();

        this.Setup(false);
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

        if (loopRunTime < 0.4) {
            this.drive.DriveFieldSpace(0, 0.2, 0);
        } else if (loopRunTime < 1.4) {
            this.drive.DriveFieldSpace(0.4, 0, 0);
//            this.intake.SetPower(-1);
//            this.conveyor.SetPower(1);
        } else {
            this.drive.DriveFieldSpace(0, 0, 0);
        }

//        Globals.telemetry.addData("Odometry X", this.odometry.GetPosition().GetX());
//        Globals.telemetry.addData("Odometry Y", this.odometry.GetPosition().GetY());
//        Globals.telemetry.addData("Odometry Yaw", this.odometry.GetYaw());

        this.Update(dt);
    }

    // Called by the FTC framework when the op mode is stopped
    public void stop() {
        this.drive.Stop();
//        this.swivel.Stop();
//        this.intake.Stop();
//        this.outtake.Stop();
//        this.conveyor.Stop();

        Globals.telemetry.addData("Status", "Stopped");
        Globals.telemetry.update();
    }
}
