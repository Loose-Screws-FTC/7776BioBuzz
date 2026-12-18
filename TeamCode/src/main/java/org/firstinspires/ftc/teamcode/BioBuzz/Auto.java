package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.robotcore.external.navigation.Position;

import java.util.ArrayDeque;
import java.util.Arrays;

@Autonomous(name = "Auto", group = "Opmode")
public class Auto extends BioBuzzOpmode {
    // Called by the FTC framework when the op mode is initialized
    public void init() {
        Globals.opmodeType = OpmodeType.AUTO;

        this.Setup();

        Inventory.StartBall = BallType.POLLEN;
        Inventory.OuttakeBalls.add(BallType.POLLEN);
        Inventory.EndBall = BallType.POLLEN;
        Inventory.TransferCount = 4;
    }

    // Called by the FTC framework when the op mode is started
    public void start() {
        this.Start();

        this.ongoing.AddStep(new SeriesStep(new ArrayDeque<>(Arrays.asList(
                new LambdaStep(() -> this.targeting.SetPreparingToFire(true)),
                new DriveToStep(this.drive, Utils.Pos2D(500, 0), 270),
                new LambdaStep(() -> {
                    this.targeting.RequestFire();
                    return Inventory.TransferCount > 0;
                }),
                new LambdaStep(() -> this.targeting.SetPreparingToFire(false)),
                new DriveToStep(this.drive, Utils.Pos2D(1000, 0), 0),
                new LambdaStep(() -> {
                    this.intake.SetPower(-1);
                    return Inventory.TransferCount < 4;
                }),
                new LambdaStep(() -> this.targeting.SetPreparingToFire(true)),
                new DriveToStep(this.drive, Utils.Pos2D(1500, 0), 90),
                new LambdaStep(() -> {
                    this.targeting.RequestFire();
                    return Inventory.TransferCount > 0;
                }),
                new LambdaStep(() -> this.targeting.SetPreparingToFire(false)),
                new LambdaStep(this::requestOpModeStop)
        ))));
    }

    // Called by the FTC framework when the op mode is looping
    public void loop() {
        this.Update();
    }

    // Called by the FTC framework when the op mode is stopped
    public void stop() {
        this.Stop();
    }
}
