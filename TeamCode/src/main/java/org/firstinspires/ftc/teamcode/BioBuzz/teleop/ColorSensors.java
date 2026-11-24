package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import android.graphics.Color;

import com.qualcomm.robotcore.hardware.ColorSensor;

import java.util.HashMap;
import java.util.Map;

public class ColorSensors {
    private static final int BALL_ALPHA_CUTOFF = 100;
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
