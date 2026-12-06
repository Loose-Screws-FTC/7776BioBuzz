package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;

@Config
public class Inventory {
    public static BallType StartBall = BallType.NONE;
    public static BallType OuttakeBall = BallType.NONE;
    public static BallType EndBall = BallType.NONE;
    public static int TransferCount = 0;

    public static void Clear() {
        StartBall = BallType.NONE;
        OuttakeBall = BallType.NONE;
        EndBall = BallType.NONE;
        TransferCount = 0;
    }

    public static BallType GetNextBall() {
        if (OuttakeBall.IsBall()) {
            return OuttakeBall;
        } else {
            return EndBall;
        }
    }

    public static void RemoveOuttakeBall() {
        TransferCount--;
        OuttakeBall = BallType.NONE;
    }

    public static void AddStartBall(BallType ball) {
        TransferCount++;
        StartBall = ball;
    }
}
