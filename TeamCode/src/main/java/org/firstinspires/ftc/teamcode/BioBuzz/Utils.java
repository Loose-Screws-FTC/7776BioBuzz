package org.firstinspires.ftc.teamcode.BioBuzz;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

public class Utils {
    public static Position Pos2D(double x, double y) {
        return new Position(DistanceUnit.MM, x, y, 0, 0);
    }

    public static double Distance(Position a, Position b) {
        double dx = a.x - b.x;
        double dy = a.y - b.y;
        double dz = a.z - b.z;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    public static YawPitchRollAngles YawAngles(double yaw) {
        return new YawPitchRollAngles(
                AngleUnit.RADIANS, yaw, 0, 0, 0
        );
    }
}
