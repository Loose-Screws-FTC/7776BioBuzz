package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import android.graphics.Color;

import com.qualcomm.robotcore.hardware.ColorSensor;

public class ColorSensors {
    private static final int BALL_ALPHA_CUTOFF = 100;
    private static final double NECTAR_BLUE_MULTIPLIER = 1.5;
    private static final double NECTAR_RED_MULTIPLIER = 1.5;
    ColorSensor sensor0;
    ColorSensor sensor1;
    ColorSensor sensor2;

    public void Init(ColorSensor _sensor0, ColorSensor _sensor1, ColorSensor _sensor2) {
        this.sensor0 = _sensor0;
        this.sensor1 = _sensor1;
        this.sensor2 = _sensor2;
    }

    public void Update() {}

    public ColorSensor GetSensor(SensorPosition position) {
        switch (position) {
            case INTAKE:
                return this.sensor0;
            case CONVEYOR_START:
                return this.sensor1;
            case CONVEYOR_END:
                return this.sensor2;
        }
        return null;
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
