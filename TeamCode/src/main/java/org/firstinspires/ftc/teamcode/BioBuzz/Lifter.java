package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.Servo;

@Config
public class Lifter implements Component {
    public static double LOW_POS = 1.0;
    public static double MID_POLLEN_POS = 0.83;
    public static double MID_NECTAR_POS = 0.80;
    public static double HIGH_POS = 0.78;

    private final Servo leftLifter;
    private final Servo rightLifter;
    private Position position = Position.LOW;

    public enum Position {
        LOW,
        MID_POLLEN,
        MID_NECTAR,
        HIGH;

        public double GetPosition() {
            switch (this) {
                case LOW:
                    return LOW_POS;
                case MID_POLLEN:
                    return MID_POLLEN_POS;
                case MID_NECTAR:
                    return MID_NECTAR_POS;
                case HIGH:
                    return HIGH_POS;
                default:
                    return Double.NaN;
            }
        }

        public static Position MidFor(BallType ball) {
            switch (ball) {
            case POLLEN:
                return MID_POLLEN;
            case BLUE_NECTAR:
            case RED_NECTAR:
                return MID_NECTAR;
            default:
                return LOW;
            }
        }
    }

    public Lifter(Servo left, Servo right) {
        this.leftLifter = left;
        this.rightLifter = right;
    }

    public void SetPosition(Position position) {
        this.position = position;
    }

    public Position GetPosition() {
        return this.position;
    }

    public void Start() {}

    public void Update() {
        this.leftLifter.setPosition(position.GetPosition());
        this.rightLifter.setPosition(position.GetPosition());
    }

    public void Stop() {}
}
