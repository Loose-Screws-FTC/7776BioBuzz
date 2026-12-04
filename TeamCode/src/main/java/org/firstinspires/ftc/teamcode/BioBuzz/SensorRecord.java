package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

@Config
public class SensorRecord {
    public static double BALL_LIGHT_ON_ALPHA_CUTOFF = 0.013;
    public static double NECTAR_BLUE_MULTIPLIER = 1.5;
    public static double NECTAR_RED_MULTIPLIER = 1.5;
    public static double BALL_LIGHT_OFF_ALPHA_CUTOFF = 0.0007;
    NormalizedColorSensor sensor;
    DetectType type;

    public enum DetectType {
        LIGHT_ON,
        LIGHT_OFF;

        public BallType GetBall(NormalizedRGBA color) {
            if (this == LIGHT_ON) {
                if (color.alpha < BALL_LIGHT_ON_ALPHA_CUTOFF) {
                    return BallType.NONE;
                }

                if (color.blue > NECTAR_BLUE_MULTIPLIER * color.green) {
                    return BallType.BLUE_NECTAR;
                } else if (color.red > NECTAR_RED_MULTIPLIER * color.green) {
                    return BallType.RED_NECTAR;
                } else {
                    return BallType.POLLEN;
                }
            } else {
                if (color.alpha < BALL_LIGHT_OFF_ALPHA_CUTOFF) {
                    return BallType.POLLEN;
                } else {
                    return BallType.NONE;
                }
            }
        }
    }

    public SensorRecord(NormalizedColorSensor sensor, DetectType type) {
        this.sensor = sensor;
        this.type = type;
    }

    public BallType GetBall(SensorPosition position) {
        NormalizedRGBA color = sensor.getNormalizedColors();

        TelemetryPacket packet = new TelemetryPacket();
        packet.put("red " + position.name(), color.red);
        packet.put("green " + position.name(), color.green);
        packet.put("blue " + position.name(), color.blue);
        packet.put("alpha " + position.name(), color.alpha);
        FtcDashboard.getInstance().sendTelemetryPacket(packet);

        return type.GetBall(color);
    }
}
