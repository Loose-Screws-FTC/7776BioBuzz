package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.Servo;

@Config
public class Lifter {
    public static double LOWERED_POSITION = 1;
    public static double RAISED_POSITION = 0.8;
    private Servo leftLifter;
    private Servo rightLifter;
    private boolean raised;
    private double position = LOWERED_POSITION;

    public Lifter(Servo left, Servo right) {
        this.leftLifter = left;
        this.rightLifter = right;
    }

    public void SetPosition(double position) {
        this.position = position;
    }
    
    public void SetRaised(boolean raised) {
        this.raised = raised;
        if (raised) {
            SetPosition(RAISED_POSITION);
        } else {
            SetPosition(LOWERED_POSITION);
        }
    }

    public boolean IsRaised() {
        return this.raised;
    }

    public void Update() {
        this.leftLifter.setPosition(position);
        this.rightLifter.setPosition(position);
    }

    public void Stop() {}
}
