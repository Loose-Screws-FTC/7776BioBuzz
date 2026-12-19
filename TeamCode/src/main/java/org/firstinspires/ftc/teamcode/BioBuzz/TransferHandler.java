package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;

import java.util.stream.Collectors;

@Config
public class TransferHandler implements Component {
    public static double PARTIAL_LIFT_DELAY = 0.5;
    public static double EXTRA_INTAKE_TIME = 0.5;

    private final BallSensors sensors;
    private final Conveyor conveyor;
    private final Intake intake;
    private final Lifter lifter;
    private final IntakeRamp ramp;

    private double partialLiftTime = Double.NaN;
    private double lastIntakeTime = Double.NEGATIVE_INFINITY;

    public TransferHandler(BallSensors sensors, Conveyor conveyor, Intake intake, Lifter lifter, IntakeRamp ramp) {
        this.sensors = sensors;
        this.conveyor = conveyor;
        this.intake = intake;
        this.lifter = lifter;
        this.ramp = ramp;
    }

    public void Start() {}

    public void Update() {
        BallType intakeBall = sensors.GetBallAt(SensorPosition.INTAKE);
        if (!ramp.IsAtEndpoint()) intakeBall = BallType.NONE;
        BallType endBall = sensors.GetBallAt(SensorPosition.CONVEYOR_END);
        BallType startBall = sensors.GetBallAt(SensorPosition.CONVEYOR_START);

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
                Inventory.OuttakeBalls.add(Inventory.EndBall);
                partialLiftTime = Globals.now + PARTIAL_LIFT_DELAY;
                Inventory.EndBall = BallType.NONE;
            }
        }

        boolean anyBalls = Inventory.TransferCount > 0 || intakeBall.IsBall();

        int knownCount = Inventory.OuttakeBalls.size()
                + (Inventory.EndBall.IsBall() ? 1 : 0);
        Inventory.TransferCount = Math.max(knownCount, Inventory.TransferCount);

        if (intakeBall.IsBall()) {
            lastIntakeTime = Globals.now;
        }

        boolean transferring = false;
        if (Inventory.OuttakeBalls.isEmpty() && anyBalls) {
            transferring = true;
        } else if (lastIntakeTime + EXTRA_INTAKE_TIME > Globals.now) {
            transferring = true;
            this.intake.SetPower(-1);
        }

        this.conveyor.SetPower(transferring ? 1 : 0);

        if (Inventory.OuttakeBalls.isEmpty()) {
            this.partialLiftTime = Double.NaN;
        }

        if (!Double.isNaN(this.partialLiftTime)) {
            if (Globals.now >= this.partialLiftTime) {
                BallType nextBall = Inventory.GetNextBall();
                if (this.lifter.GetPosition() == Lifter.Position.LOW
                        && nextBall.IsBall()) {
                    this.lifter.SetPosition(Lifter.Position.MidFor(nextBall));
                }
                this.partialLiftTime = Double.NaN;
            }
        }

        Globals.packet.put("intakeBall", intakeBall);
        Globals.packet.put("outtakeBalls", Inventory.OuttakeBalls.stream()
                .map((type) -> type.toString())
                .collect(Collectors.joining(", ")));
        Globals.packet.put("endBall", Inventory.EndBall);
        Globals.packet.put("transferCount", Inventory.TransferCount);
    }

    public void Stop() {}
}
