package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

public class TargetingHandler {
    private static final double SAFE_FIRING_VELOCITY = 0.05;
    private static final double SAFE_SWIVEL_ANGLE_DEVIATION = Math.toRadians(2);
    private static final double SAFE_RPM_DEVIATION = 20;
    public static final double WARM_RPM = 1000;

    private final Limelight limelight;
    private final Outtake outtake;
    private final Hood hood;
    private final Swivel swivel;

    private boolean preparingToFire = false;
    private boolean locatedTag = false;

    public TargetingHandler(Limelight limelight, Outtake outtake, Hood hood, Swivel swivel) {
        this.limelight = limelight;
        this.outtake = outtake;
        this.hood = hood;
        this.swivel = swivel;
    }

    public void SetPreparingToFire(boolean preparing) {
        this.preparingToFire = preparing;
    }

    public boolean IsReadyToFire() {
        if (!this.preparingToFire) return false;
        if (!locatedTag) return false;
        if (this.GetOuttakeBall() == BallType.NONE) return false;
        if (Math.abs(this.swivel.GetAngularVelocity()) > SAFE_FIRING_VELOCITY) return false;
        double swivelAngleDeviation = Math.abs(this.swivel.GetCurrentAngle() - this.swivel.GetTargetAngle());
        if (swivelAngleDeviation > SAFE_SWIVEL_ANGLE_DEVIATION) return false;
        double RPMDeviation = this.outtake.GetOuttakeRPM() / this.outtake.GetTargetRPM();
        if (RPMDeviation > SAFE_RPM_DEVIATION) return false;
        if (this.hood.IsActuating()) return false;
        return true;
    }

    public void RequestFire() {
        if (IsReadyToFire()) {
            // TODO: set the outtake ball to none, as there isn't a next ball in the outtake yet
            this.outtake.AddLifterCycles(1);
        }
    }

    // the next ball to be fired, but may still be in transfer
    private BallType GetNextBall() {
        // TODO: pull this info from system looking at color sensor
        return BallType.POLLEN;
    }

    // the ball currently in the outtake, ready to be fired
    // this is either the same as GetNextBall() or BallType.NONE
    private BallType GetOuttakeBall() {
        // TODO: pull this info from system looking at color sensor
        return BallType.POLLEN;
    }

    private double ComputeOuttakeRPM(double apriltagDistance) {
        if (GetNextBall().IsNectar()) {
            return 1800;
        } else {
            return 1600;
        }
    }

    public void Update() {
        this.hood.SetPosition(HoodPosition.FromBallType(GetNextBall()));

        if (!this.preparingToFire) {
            this.outtake.SetOuttakeRPM(0);
            return;
        }

        // TODO: use readings from the limelight to check whether we see a tag
        locatedTag = true;
        if (locatedTag) {
            // use the limelight to get the angle to the april tag
            double apriltagAngle = 0;
            // and the distance
            double apriltagDistance = 0;

            this.swivel.SetTargetAngle(this.swivel.GetCurrentAngle() + apriltagAngle);

            this.outtake.SetOuttakeRPM(ComputeOuttakeRPM(apriltagDistance));

            // TODO: set the hood's tilt
        } else {
            this.outtake.SetOuttakeRPM(WARM_RPM);
        }
    }
}
