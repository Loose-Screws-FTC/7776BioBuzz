package org.firstinspires.ftc.teamcode.BioBuzz;

public enum Alliance {
    RED,
    BLUE;

    public BallType NectarType() {
        switch (this) {
        case RED:
            return BallType.RED_NECTAR;
        case BLUE:
            return BallType.BLUE_NECTAR;
        default:
            return BallType.NONE;
        }
    }
}
