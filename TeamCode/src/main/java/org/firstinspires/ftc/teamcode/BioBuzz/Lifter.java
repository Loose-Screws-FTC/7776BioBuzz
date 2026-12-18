package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.Servo;

@Config
public class Lifter implements Component {
    private final Servo leftLifter;
    private final Servo rightLifter;
    private Position position = Position.LOW;

    public enum Position {
        LOW(0.9),
        MID(0.83),
        HIGH(0.2);

        private final double position;

        Position(double position) {
            this.position = position;
        }

        public double GetPosition() {
            return this.position;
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
