package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;

@Config
public class TargetingHandler implements Component {
    public static double TEMP_RPM = 3400;
    public static double TEMP_TILT = 0.57;
    public static double LIFTER_RAISE_TIME = 0.5;
    public static double SAFE_FIRING_VELOCITY = 0.05;
    public static double SAFE_SWIVEL_ANGLE_DEVIATION = Math.toRadians(5);
    public static double SAFE_RPM_DEVIATION = 20;
    public static double WARM_RPM = 1000;
    public static double VECTORING_AMOUNT = 0;

    private final Limelight limelight;
    private final Outtake outtake;
    private final Lifter lifter;
    private final Hood hood;
    private final Swivel swivel;
    private final Drive drive;

    private boolean preparingToFire = false;
    private boolean locatedTag = false;
    private boolean atRPM = false;

    private double lastOuttakeTime = Double.NaN;

    public TargetingHandler(Limelight limelight, Outtake outtake, Lifter lifter, Hood hood, Swivel swivel, Drive drive) {
        this.limelight = limelight;
        this.outtake = outtake;
        this.lifter = lifter;
        this.hood = hood;
        this.swivel = swivel;
        this.drive = drive;

    }

    public void SetPreparingToFire(boolean preparing) {
        this.preparingToFire = preparing;
    }

    public boolean IsReadyToFire() {
        if (!this.preparingToFire) return false;
        Globals.telemetry.addData("preparing", true);
        if (!locatedTag) return false;
        boolean noOuttakeBalls = Inventory.OuttakeBalls.isEmpty();
        Globals.telemetry.addData("noOuttakeBalls", noOuttakeBalls);
        if (noOuttakeBalls) return false;
        Globals.telemetry.addData("swivel velocity", Math.abs(this.swivel.GetAngularVelocity()));
        if (Math.abs(this.swivel.GetAngularVelocity()) > SAFE_FIRING_VELOCITY) return false;
        double swivelAngleDeviation = Math.abs(this.swivel.GetCurrentAngle() - this.swivel.GetTargetAngle());
        Globals.telemetry.addData("swivel deviation", swivelAngleDeviation);
        if (swivelAngleDeviation > SAFE_SWIVEL_ANGLE_DEVIATION) return false;
        Globals.telemetry.addData("atRPM", this.atRPM);
        if (!atRPM) return false;
        Globals.telemetry.addData("actuating", this.hood.IsActuating());
        if (this.hood.IsActuating()) return false;
        boolean lifterRaised = this.lifter.GetPosition() == Lifter.Position.HIGH;
        Globals.telemetry.addData("raised", lifterRaised);
        if (lifterRaised) return false;
        return true;
    }

    public void RequestFire() {
        if (IsReadyToFire()) {
            Inventory.RemoveOuttakeBall();
            lastOuttakeTime = Globals.now;
            this.lifter.SetPosition(Lifter.Position.HIGH);
        }
    }

    private double ComputeOuttakeRPM(double dist) {
        if (Inventory.GetNextBall().IsNectar()) {
            return TEMP_RPM;
        } else {
            return TEMP_RPM;
        }
    }

    private double ComputeHoodTilt(double dist) {
        return TEMP_TILT;
    }

    public Position GetHivePosition() {
        Position pos = Globals.pose.getPosition();
        double yOff;
        switch (Globals.alliance) {
            case RED:
                yOff = -336.55;
                break;
            case BLUE:
                yOff = 336.55;
                break;
            default:
                return null;
        }
        if (pos.y > yOff) {
            yOff -= VECTORING_AMOUNT;
        } else {
            yOff += VECTORING_AMOUNT;
        }
        double xOff;
        if (pos.x > 508) {
            xOff = 355.6;
        } else if (pos.x < -508) {
            xOff = -355.6;
        } else {
            return null;
        }
        return new Position(
                DistanceUnit.MM,
                xOff,
                yOff,
                1371.6,
                0
        );
    }

    public void Start() {}

    public void Update() {
        this.atRPM = false;

        if (lastOuttakeTime + LIFTER_RAISE_TIME < Globals.now) {
            lastOuttakeTime = Double.NaN;
            this.lifter.SetPosition(Lifter.Position.LOW);
        }

        this.limelight.UpdateAngle(this.swivel.GetCurrentAngle());
        Pose3D pose = this.limelight.GetPose();
        if (pose != null) {
            Globals.pose = pose;
        }

        this.hood.SetPosition(HoodPosition.FromBallType(Inventory.GetNextBall()));

        Position hivePos = this.GetHivePosition();
        double targetRPM;
        if (hivePos != null) {
            Globals.packet.fieldOverlay()
                    .setFill("yellow")
                    .fillCircle(hivePos.x / 25.4, hivePos.y / 25.4, 1);

            double relX = (hivePos.x - Globals.pose.getPosition().x);
            double relY = (hivePos.y - Globals.pose.getPosition().y);

            double apriltagDistance = Math.hypot(relX, relY);
            double absAngle = Math.atan2(relY, relX);
            double swivelAngle = absAngle - Globals.getYaw();

            this.swivel.SetTargetAngle(swivelAngle);
            if (!this.swivel.HasFullRange() && this.preparingToFire) {
                this.drive.SetTargetAngle(absAngle);
            }

//            this.hood.SetTilt(this.ComputeHoodTilt(apriltagDistance));

            Globals.packet.put("apriltagDistance", apriltagDistance);

            if (this.preparingToFire) {
                targetRPM = this.ComputeOuttakeRPM(apriltagDistance);
                double RPMDeviation = Math.abs(this.outtake.GetOuttakeRPM() - targetRPM);
                this.atRPM = RPMDeviation <= SAFE_RPM_DEVIATION;
            } else {
                targetRPM = 0;
            }
        } else {
            targetRPM = this.preparingToFire ? TEMP_RPM : 0;
        }

        this.outtake.SetOuttakeRPM(targetRPM);

        Globals.packet.put("outtake RPM", this.outtake.GetOuttakeRPM());
        Globals.telemetry.addData("TEMP_RPM", TEMP_RPM);

        locatedTag = true;

//        LLResultTypes.FiducialResult result = limelight.GetAprilTagResult(31);
//        locatedTag = result != null;
//        Globals.packet.put("targetxangle", result != null ? result.getTargetXDegrees() : 0);
//
//        if (locatedTag) {
//            Pose3D relativePose = result.getTargetPoseRobotSpace();
//            // use the limelight to get the angle to the april tag
//            double apriltagAngle = Math.toRadians(result.getTargetXDegrees());
//            // and the distance
//            double relX = relativePose.getPosition().x;
//            double relY = relativePose.getPosition().y;
//            double relZ = relativePose.getPosition().z;
//            double apriltagDistance = Math.sqrt(relX * relX + relY * relY + relZ * relZ);
//
//            double swivelAngle = this.swivel.GetCurrentAngle() + apriltagAngle;
//            double absAngle = Globals.getYaw() + swivelAngle;
//
//            this.swivel.SetTargetAngle(swivelAngle);
//            this.drive.SetTargetAngle(absAngle);
//
//            this.outtake.SetOuttakeRPM(ComputeOuttakeRPM(apriltagDistance));
//        } else {
//            this.outtake.SetOuttakeRPM(WARM_RPM);
//        }
    }

    public void Stop() {}
}
