package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.hardware.DistanceSensor;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class BallDistanceSensor implements BallSensor {
    public static double BALL_DISTANCE_CUTOFF = 50.0;
    private final DistanceSensor sensor;

    public BallDistanceSensor(DistanceSensor sensor) {
        this.sensor = sensor;
    }

    public BallType GetBall(SensorPosition position) {
        double distance = sensor.getDistance(DistanceUnit.MM);
        Globals.packet.put(position.name() + " distance", distance);
        return distance < BALL_DISTANCE_CUTOFF
                ? BallType.POLLEN : BallType.NONE;
    }
}
