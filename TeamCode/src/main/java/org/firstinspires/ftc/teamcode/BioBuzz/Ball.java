package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import java.util.concurrent.ThreadLocalRandom;

public class Ball {
    private BallPosition position;
    private BallType type;
    private int id;

    public Ball(BallPosition position, BallType type) {
        this.position = position;
        this.type = type;
        this.id = ThreadLocalRandom.current().nextInt(100000, 1000000); // Generate a random 6-digit ID
    }

    public BallPosition GetPosition() {
        return position;
    }

    public void SetPosition(BallPosition position) {
        this.position = position;
    }

    public BallType GetType() {
        return type;
    }

    public void SetType(BallType type) {
        this.type = type;
    }

    public int GetId() {
        return id;
    }

    public void SetId(int id) {
        this.id = id;
    }

    public void MoveForwards() {
        switch (position) {
            case INTAKE:
                position = BallPosition.CONVEYOR_LOWER;
                break;
            case CONVEYOR_LOWER:
                position = BallPosition.CONVEYOR_UPPER;
                break;
            case CONVEYOR_UPPER:
                position = BallPosition.OUTTAKE;
                break;
            case OUTTAKE:
                position = BallPosition.NONE;
                break;
        }
    }
}
