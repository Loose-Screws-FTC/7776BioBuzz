package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Dumb Auto Moves Right", group = "Opmode")
public class DumbAutoMovesRight extends BioBuzzOpmode {
    private double loopStartTime;

    // Called by the FTC framework when the op mode is initialized
    public void init() {
        this.Setup(false);
    }

    // Called by the FTC framework when the op mode is started
    public void start() {
        this.Update();
        loopStartTime = Globals.now;
    }

    // Called by the FTC framework when the op mode is looping
    public void loop() {
        Globals.telemetry.addData("Delta Time", Globals.dt);

        double loopRunTime = Globals.now - loopStartTime;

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

        this.Update();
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
