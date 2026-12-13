package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Globals {
    public static Telemetry telemetry;
    public static Gamepad gamepad1 = null;
    public static Gamepad gamepad2 = null;
    public static VoltageSensor voltageSensor;
    public static TelemetryPacket packet = new TelemetryPacket();
    public static double now = 0;
    public static double dt = 0;
}
