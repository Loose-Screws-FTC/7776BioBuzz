package org.firstinspires.ftc.teamcode.BioBuzz;

public class TransferHandler implements Component {
    private final ColorSensors sensors;
    private final Conveyor conveyor;
    private final Intake intake;
    private final Lifter lifter;
    private final IntakeRamp ramp;

    private double lifterDownTime = 0;

    public TransferHandler(ColorSensors sensors, Conveyor conveyor, Intake intake, Lifter lifter, IntakeRamp ramp) {
        this.sensors = sensors;
        this.conveyor = conveyor;
        this.intake = intake;
        this.lifter = lifter;
        this.ramp = ramp;
    }

    public void Update() {
        BallType intakeBall = sensors.GetBallAt(SensorPosition.INTAKE);
        if (!ramp.IsAtEndpoint()) intakeBall = BallType.NONE;
        BallType endBall = sensors.GetBallAt(SensorPosition.CONVEYOR_END);
        BallType startBall = sensors.GetBallAt(SensorPosition.CONVEYOR_START);

        Globals.telemetry.addData("count", Inventory.TransferCount);

        if (startBall.IsBall()) {
            if (Inventory.StartBall == BallType.NONE) {
                Inventory.AddStartBall(startBall);
            }
        } else {
            Inventory.StartBall = BallType.NONE;
        }

        if (endBall.IsBall()) {
            Inventory.EndBall = endBall;
        } else {
            if (Inventory.EndBall.IsBall()) {
                if (Inventory.OuttakeBall == BallType.NONE) {
                    Inventory.OuttakeBall = Inventory.EndBall;
                }
                Inventory.EndBall = BallType.NONE;
            }
        }

        boolean anyBalls = Inventory.TransferCount > 0 || intakeBall.IsBall();

        boolean transferring = false;
        if (Inventory.OuttakeBall == BallType.NONE && anyBalls) {
            transferring = true;
        } else if (intakeBall.IsBall()) {
            transferring = true;
            this.intake.SetPower(-1);
        }

        this.conveyor.SetPower(transferring ? 1 : 0);
    }

    public void Stop() {}
}
