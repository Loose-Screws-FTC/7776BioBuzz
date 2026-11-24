package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

public enum BallType {
    NONE,
    POLLEN,
    RED_NECTAR,
    BLUE_NECTAR;

    public boolean IsBall() {
        return this != NONE;
    }

    public boolean IsNectar() {
        return this == RED_NECTAR || this == BLUE_NECTAR;
    }
}
