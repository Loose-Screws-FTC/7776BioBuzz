package org.firstinspires.ftc.teamcode.BioBuzz;

import org.firstinspires.ftc.robotcore.external.navigation.Position;

public class DriveToStep implements Step {
    private final Drive drive;
    private final Position targetPosition;
    private final double targetRotation;

    public DriveToStep(Drive drive, Position position, double rotation) {
        this.drive = drive;
        this.targetPosition = position;
        this.targetRotation = Math.toRadians(rotation);
    }

    public void Start(OngoingSteps ongoing) {
        this.drive.GoToTarget(this.targetPosition, this.targetRotation);
    }

    public boolean Update(OngoingSteps ongoing) {
        return !this.drive.IsAtTarget();
    }

    public void Stop(OngoingSteps ongoing) {}
}
