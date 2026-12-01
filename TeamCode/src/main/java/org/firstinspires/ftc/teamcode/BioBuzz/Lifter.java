package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.hardware.Servo;

public class Lifter {
    private static final double LOWERED_POSITION = 0;
    private static final double RAISED_POSITION = 0.1733;
    Servo leftLifter;
    Servo rightLifter;

    public Lifter(Servo left, Servo right) {
        this.leftLifter = left;
        this.rightLifter = right;
    }

    public void SetPosition(double position) {
        this.leftLifter.setPosition(position);
        this.rightLifter.setPosition(position);
    }
    
    public void SetRaised(boolean raised) {
        if (raised) {
            SetPosition(RAISED_POSITION);
        } else {
            SetPosition(LOWERED_POSITION);
        }
    }

    public void Update() {}

    public void Stop() {}
}
