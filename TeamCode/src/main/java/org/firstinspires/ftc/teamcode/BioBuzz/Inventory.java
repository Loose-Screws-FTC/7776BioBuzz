package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;

@Config
public class Inventory {
    public static BallType IntakeBall = BallType.NONE;
    public static BallType OuttakeBall = BallType.NONE;
    public static BallType TwoBall = BallType.NONE;
    public static int BallCount = 0;

    public static void Clear() {
        IntakeBall = BallType.NONE;
        OuttakeBall = BallType.NONE;
        TwoBall = BallType.NONE;
        BallCount = 0;
    }

    public static BallType GetNextBall() {
        if (OuttakeBall.IsBall()) {
            return OuttakeBall;
        } else {
            return TwoBall;
        }
    }

    public static void RemoveOuttakeBall() {
        BallCount--;
        OuttakeBall = BallType.NONE;
    }

    public static void AddIntakeBall(BallType ball) {
        BallCount++;
        IntakeBall = ball;
    }
}
