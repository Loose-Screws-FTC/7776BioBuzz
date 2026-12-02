package org.firstinspires.ftc.teamcode.BioBuzz;

import android.graphics.Color;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.hardware.ColorSensor;

import java.util.HashMap;
import java.util.Map;

public class ColorSensors {
    private static final int BALL_ALPHA_CUTOFF = 4;
    private static final double NECTAR_BLUE_MULTIPLIER = 1.5;
    private static final double NECTAR_RED_MULTIPLIER = 1.5;
    Map<SensorPosition, ColorSensor> sensors = new HashMap<>();

    public void RegisterSensor(SensorPosition position, ColorSensor sensor) {
        this.sensors.put(position, sensor);
    }

    public void Update() {}

    public ColorSensor GetSensor(SensorPosition position) {
        return this.sensors.get(position);
    }

    public BallType GetBallAt(SensorPosition position) {
        ColorSensor sensor = GetSensor(position);
        if (sensor == null) return BallType.NONE;
        int color = sensor.argb();

        TelemetryPacket packet = new TelemetryPacket();
        packet.put("red " + position.name(), Color.red(color));
        packet.put("green " + position.name(), Color.green(color));
        packet.put("blue " + position.name(), Color.blue(color));
        packet.put("alpha " + position.name(), Color.alpha(color));
        FtcDashboard.getInstance().sendTelemetryPacket(packet);

        if (Color.alpha(color) < BALL_ALPHA_CUTOFF) {
            return BallType.NONE;
        }

        if (Color.blue(color) > NECTAR_BLUE_MULTIPLIER * Color.green(color)) {
            return BallType.BLUE_NECTAR;
        } else if (Color.red(color) > NECTAR_RED_MULTIPLIER * Color.green(color)) {
            return BallType.RED_NECTAR;
        } else {
            return BallType.POLLEN;
        }
    }
}
