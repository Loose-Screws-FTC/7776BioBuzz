package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

@TeleOp(name = "Red1Init", group = "Opmode")
public class Red1Init extends BioBuzzOpmode {
    public void init() {
        Globals.alliance = Alliance.RED;
        Globals.pose = new Pose3D(
                Utils.Pos2D(0, 0),
                Utils.YawAngles(Math.toRadians(90))
        );
        Globals.driverRotation = Math.toRadians(90);

        this.Setup(OpmodeType.AUTO);
    }

    public void start() {
        this.Update();
    }

    public void loop() {
        Globals.telemetry.addData("Status", "done");
        this.Update();
    }

    public void stop() {
        this.Stop();

        Inventory.Clear();
    }
}
