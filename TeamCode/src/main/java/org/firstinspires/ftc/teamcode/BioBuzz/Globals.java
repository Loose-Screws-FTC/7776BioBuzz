package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

public class Globals {
    public static Telemetry telemetry;
    public static Gamepad gamepad1 = null;
    public static Gamepad gamepad2 = null;
    public static VoltageSensor voltageSensor;
    public static TelemetryPacket packet = new TelemetryPacket();
    public static double now = 0;
    public static double dt = 0;
    public static Pose3D pose = new Pose3D(new Position(),
            new YawPitchRollAngles(AngleUnit.RADIANS, 0, 0, 0, 0));
    public static Alliance alliance = Alliance.RED;
    public static OpmodeType opmodeType = OpmodeType.TELEOP;
    public static final double FIELD_SIZE = 3580.0;

    public static double getYaw() {
        return pose.getOrientation().getYaw(AngleUnit.RADIANS);
    }
}
