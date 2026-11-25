package org.firstinspires.ftc.teamcode.BioBuzz;

public class Inventory {
    public static BallType OuttakeBall = BallType.NONE;
    public static BallType NextBall = BallType.NONE;

    public static void Clear() {
        OuttakeBall = BallType.NONE;
        NextBall = BallType.NONE;
    }
}
