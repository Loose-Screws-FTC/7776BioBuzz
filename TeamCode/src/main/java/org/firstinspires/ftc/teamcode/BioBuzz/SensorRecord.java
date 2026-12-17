package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

@Config
public class SensorRecord {
    public static double BALL_V2_ALPHA_CUTOFF = 0.013;
    public static double BALL_V3_ALPHA_CUTOFF = 0.013;
    public static double NECTAR_BLUE_MULTIPLIER = 1.5;
    public static double NECTAR_RED_MULTIPLIER = 1.5;
//    public static double BALL_LIGHT_OFF_ALPHA_CUTOFF = 0.0007;
    NormalizedColorSensor sensor;
    DetectType type;

    public enum DetectType {
        V2,
        V3;

        public BallType GetBall(NormalizedRGBA color) {
            double cutoff;
            switch (this) {
            case V2:
                cutoff = BALL_V2_ALPHA_CUTOFF;
                break;
            case V3:
                cutoff = BALL_V3_ALPHA_CUTOFF;
                break;
            default:
                return null;
            }
            if (color.alpha < cutoff) {
                return BallType.NONE;
            }

            if (color.blue > NECTAR_BLUE_MULTIPLIER * color.green) {
                return BallType.BLUE_NECTAR;
            } else if (color.red > NECTAR_RED_MULTIPLIER * color.green) {
                return BallType.RED_NECTAR;
            } else {
                return BallType.POLLEN;
            }

//            if (color.alpha < BALL_LIGHT_OFF_ALPHA_CUTOFF) {
//                return BallType.POLLEN;
//            } else {
//                return BallType.NONE;
//            }
        }
    }

    public SensorRecord(NormalizedColorSensor sensor, DetectType type) {
        this.sensor = sensor;
        this.type = type;
    }

    public BallType GetBall(SensorPosition position) {
        NormalizedRGBA color = sensor.getNormalizedColors();

        Globals.packet.put(position.name() + " B red", color.red);
        Globals.packet.put(position.name() + " C green", color.green);
        Globals.packet.put(position.name() + " A blue", color.blue);
        Globals.packet.put(position.name() + " D alpha", color.alpha);

        return type.GetBall(color);
    }
}
