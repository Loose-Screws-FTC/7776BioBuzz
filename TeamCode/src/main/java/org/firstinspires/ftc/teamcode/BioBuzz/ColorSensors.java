package org.firstinspires.ftc.teamcode.BioBuzz;

import android.graphics.Color;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

import java.util.HashMap;
import java.util.Map;

public class ColorSensors implements Component {
    Map<SensorPosition, SensorRecord> sensors = new HashMap<>();

    public void RegisterSensor(SensorPosition position, SensorRecord sensor) {
        this.sensors.put(position, sensor);
    }

    public void Start() {}

    public void Update() {}

    public SensorRecord GetSensor(SensorPosition position) {
        return this.sensors.get(position);
    }

    public BallType GetBallAt(SensorPosition position) {
        SensorRecord sensor = GetSensor(position);
        if (sensor == null) return BallType.NONE;
        return sensor.GetBall(position);
    }

    public void Stop() {}
}
