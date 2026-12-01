package org.firstinspires.ftc.teamcode.BioBuzz;

public class TargetingHandler {
    private static final double SAFE_FIRING_VELOCITY = 0.05;
    private static final double SAFE_SWIVEL_ANGLE_DEVIATION = Math.toRadians(2);
    private static final double SAFE_RPM_DEVIATION = 20;
    public static final double WARM_RPM = 1000;

    private final Limelight limelight;
    private final Outtake outtake;
    private final Lifter lifter;
    private final Hood hood;
    private final Swivel swivel;

    private boolean preparingToFire = false;
    private boolean locatedTag = false;

    public TargetingHandler(Limelight limelight, Outtake outtake, Lifter lifter, Hood hood, Swivel swivel) {
        this.limelight = limelight;
        this.outtake = outtake;
        this.lifter = lifter;
        this.hood = hood;
        this.swivel = swivel;
    }

    public void SetPreparingToFire(boolean preparing) {
        this.preparingToFire = preparing;
    }

    public boolean IsReadyToFire() {
        if (!this.preparingToFire) return false;
        Globals.telemetry.addData("preparing", true);
        if (!locatedTag) return false;
        Globals.telemetry.addData("outtake ball", Inventory.OuttakeBall);
        if (Inventory.OuttakeBall == BallType.NONE) return false;
        Globals.telemetry.addData("swivel velocity", Math.abs(this.swivel.GetAngularVelocity()));
        if (Math.abs(this.swivel.GetAngularVelocity()) > SAFE_FIRING_VELOCITY) return false;
        double swivelAngleDeviation = Math.abs(this.swivel.GetCurrentAngle() - this.swivel.GetTargetAngle());
        Globals.telemetry.addData("swivel deviation", swivelAngleDeviation);
        if (swivelAngleDeviation > SAFE_SWIVEL_ANGLE_DEVIATION) return false;
        double RPMDeviation = Math.abs(this.outtake.GetOuttakeRPM() - this.outtake.GetTargetRPM());
        Globals.telemetry.addData("RPMDeviation", RPMDeviation);
        if (RPMDeviation > SAFE_RPM_DEVIATION) return false;
        Globals.telemetry.addData("actuating", this.hood.IsActuating());
        if (this.hood.IsActuating()) return false;
        return true;
    }

    public void RequestFire() {
        if (IsReadyToFire()) {
            Inventory.OuttakeBall = BallType.NONE;
            Inventory.NextBall = BallType.NONE;
            this.lifter.SetRaised(true);
        }
    }

    private double ComputeOuttakeRPM(double apriltagDistance) {
        if (Inventory.NextBall.IsNectar()) {
            return 1800;
        } else {
            return 1600;
        }
    }

    public void Update() {
        this.hood.SetPosition(HoodPosition.FromBallType(Inventory.NextBall));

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

//            this.swivel.SetTargetAngle(this.swivel.GetCurrentAngle() + apriltagAngle);

            this.outtake.SetOuttakeRPM(ComputeOuttakeRPM(apriltagDistance));

            // TODO: set the hood's tilt
        } else {
            this.outtake.SetOuttakeRPM(WARM_RPM);
        }
    }
}
