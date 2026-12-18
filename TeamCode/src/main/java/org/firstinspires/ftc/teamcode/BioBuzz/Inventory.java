package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;

import java.util.ArrayDeque;
import java.util.Queue;

@Config
public class Inventory {
    public static BallType StartBall = BallType.NONE;
    public static Queue<BallType> OuttakeBalls = new ArrayDeque<>();
    public static BallType EndBall = BallType.NONE;
    public static int TransferCount = 0;

    public static void Clear() {
        StartBall = BallType.NONE;
        OuttakeBalls = new ArrayDeque<>();
        EndBall = BallType.NONE;
        TransferCount = 0;
    }

    public static BallType GetNextBall() {
        BallType outtakeBall = OuttakeBalls.peek();
        if (outtakeBall != null) {
            return outtakeBall;
        } else {
            return EndBall;
        }
    }

    public static void RemoveOuttakeBall() {
        TransferCount--;
        OuttakeBalls.poll();
    }

    public static void AddStartBall(BallType ball) {
        TransferCount++;
        StartBall = ball;
    }
}
