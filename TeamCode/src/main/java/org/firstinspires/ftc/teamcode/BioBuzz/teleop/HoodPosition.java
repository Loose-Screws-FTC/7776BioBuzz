package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

public enum HoodPosition {
    NECTAR,
    POLLEN;

    public static HoodPosition FromBallType(BallType type) {
        return type.IsNectar() ? NECTAR : POLLEN;
    }
}
