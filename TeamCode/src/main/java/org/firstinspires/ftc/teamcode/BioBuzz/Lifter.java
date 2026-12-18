package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.Servo;

@Config
public class Lifter implements Component {
    public static double LOW_POS = 1.0;
    public static double MID_POS = 0.83;
    public static double HIGH_POS = 0.78;

    private final Servo leftLifter;
    private final Servo rightLifter;
    private Position position = Position.LOW;

    public enum Position {
        LOW,
        MID,
        HIGH;

        public double GetPosition() {
            switch (this) {
                case LOW:
                    return LOW_POS;
                case MID:
                    return MID_POS;
                case HIGH:
                    return HIGH_POS;
                default:
                    return Double.NaN;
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
