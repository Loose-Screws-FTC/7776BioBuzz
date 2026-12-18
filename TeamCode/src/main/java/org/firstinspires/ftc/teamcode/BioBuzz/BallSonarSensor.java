package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.AnalogInput;

@Config
public class BallSonarSensor implements BallSensor {
    public static double DETECT_DISTANCE = 30.0;

    private final AnalogInput sensor;

    public BallSonarSensor(AnalogInput sensor) {
        this.sensor = sensor;
    }

    public BallType GetBall(SensorPosition position) {
        double distance = sensor.getVoltage() / 3.3 * 512;
        Globals.packet.put(position.name() + " distance", distance);
        return distance < DETECT_DISTANCE
                ? BallType.POLLEN : BallType.NONE;
    }
}
