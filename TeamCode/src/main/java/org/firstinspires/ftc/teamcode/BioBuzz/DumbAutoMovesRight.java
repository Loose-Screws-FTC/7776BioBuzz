package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Dumb Auto Moves Right", group = "Opmode")
public class DumbAutoMovesRight extends BioBuzzOpmode {
    private double loopStartTime;

    // Called by the FTC framework when the op mode is initialized
    public void init() {
        this.Setup(OpmodeType.AUTO);

        this.InitPreloads();
    }

    // Called by the FTC framework when the op mode is started
    public void start() {
        this.Update();
        loopStartTime = Globals.now;

        this.drive.SetTargetAngle(Globals.getYaw());
    }

    // Called by the FTC framework when the op mode is looping
    public void loop() {
        Globals.telemetry.addData("Delta Time", Globals.dt);

        double loopRunTime = Globals.now - loopStartTime;

        double i = Globals.alliance == Alliance.RED ? 1 : -1;

        if (loopRunTime < 0.4) {
            this.drive.DriveFieldSpace(new Vector2(0.2 * i, 0), 0);
        } else if (loopRunTime < 1.4) {
            this.drive.DriveFieldSpace(new Vector2(0, -0.4 * i), 0);
//            this.intake.SetPower(-1);
//            this.conveyor.SetPower(1);
        } else {
            this.drive.DriveFieldSpace(new Vector2(0, 0), 0);
        }

//        Globals.telemetry.addData("Odometry X", this.odometry.GetPosition().GetX());
//        Globals.telemetry.addData("Odometry Y", this.odometry.GetPosition().GetY());
//        Globals.telemetry.addData("Odometry Yaw", this.odometry.GetYaw());

        this.Update();
    }

    // Called by the FTC framework when the op mode is stopped
    public void stop() {
        this.Stop();
    }
}
