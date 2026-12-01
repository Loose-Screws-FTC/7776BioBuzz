package org.firstinspires.ftc.teamcode.BioBuzz;

public class TransferHandler {
    private static final double LIFTER_OFFSET = 0.2;
    private final ColorSensors sensors;
    private final Conveyor conveyor;
    private final Intake intake;
    private final Lifter lifter;


    public TransferHandler(ColorSensors sensors, Conveyor conveyor, Intake intake, Lifter lifter) {
        this.sensors = sensors;
        this.conveyor = conveyor;
        this.intake = intake;
        this.lifter = lifter;
    }

    public void Update() {
        BallType intakeBall = sensors.GetBallAt(SensorPosition.INTAKE);
        if (intakeBall.IsBall()) {
            this.intake.SetPower(-0.5);
        }
        BallType endBall = sensors.GetBallAt(SensorPosition.CONVEYOR_END);
        if (endBall.IsBall()) {
            Inventory.NextBall = endBall;
        } else if (Inventory.NextBall.IsBall() && Inventory.OuttakeBall == BallType.NONE) {
            Inventory.OuttakeBall = Inventory.NextBall;
        }

        if (endBall.IsBall() && Inventory.OuttakeBall.IsBall()) {
            this.conveyor.SetPower(-1);
        } else if (endBall.IsBall()) {
            this.conveyor.SetPower(0.5);
        } else {
            this.conveyor.SetPower(1);
        }
    }

    public void Stop() {}
}
