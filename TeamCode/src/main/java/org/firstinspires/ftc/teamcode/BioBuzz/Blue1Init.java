package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

@TeleOp(name = "Blue1Init", group = "Opmode")
public class Blue1Init extends BioBuzzOpmode {
    public void init() {
        Globals.alliance = Alliance.BLUE;
        Globals.pose = new Pose3D(
                new Position(
                        DistanceUnit.MM,
                        0,
                        0,
                        0,
                        0
                ),
                new YawPitchRollAngles(
                        AngleUnit.DEGREES,
                        270, 0, 0,
                        0
                )
        );

        this.Setup(true);
    }

    public void start() {
        this.Update();
    }

    public void loop() {
        Globals.telemetry.addData("Status", "done");
        this.Update();
    }

    public void stop() {this.Stop();}
}
