package org.firstinspires.ftc.teamcode.BioBuzz;

public enum HoodPosition {
    NECTAR,
    POLLEN;

    public static HoodPosition FromBallType(BallType type) {
        return type.IsNectar() ? NECTAR : POLLEN;
    }
}
