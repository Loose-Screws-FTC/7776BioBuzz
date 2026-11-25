package org.firstinspires.ftc.teamcode.BioBuzz;

public class TransferHandler {
    private static final double LIFTER_OFFSET = 0.2;
    private final ColorSensors sensors;
    private final Conveyor conveyor;
    private final Intake intake;
    private final Outtake outtake;


    public TransferHandler(ColorSensors sensors, Conveyor conveyor, Intake intake, Outtake outtake) {
        this.sensors = sensors;
        this.conveyor = conveyor;
        this.intake = intake;
        this.outtake = outtake;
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
            this.outtake.SetLifterOffset(LIFTER_OFFSET);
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
