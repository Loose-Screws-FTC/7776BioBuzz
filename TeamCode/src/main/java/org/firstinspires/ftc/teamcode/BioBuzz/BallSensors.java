package org.firstinspires.ftc.teamcode.BioBuzz;

import java.util.HashMap;
import java.util.Map;

public class BallSensors implements Component {
    Map<SensorPosition, BallSensor> sensors = new HashMap<>();

    public void RegisterSensor(SensorPosition position, BallSensor sensor) {
        this.sensors.put(position, sensor);
    }

    public void Start() {}

    public void Update() {}

    public BallColorSensor GetSensor(SensorPosition position) {
        return this.sensors.get(position);
    }

    public BallType GetBallAt(SensorPosition position) {
        BallColorSensor sensor = GetSensor(position);
        if (sensor == null) return BallType.NONE;
        return sensor.GetBall(position);
    }

    public void Stop() {}
}
