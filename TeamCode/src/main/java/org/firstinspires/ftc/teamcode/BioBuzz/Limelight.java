package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;

public class Limelight implements Component {
    public static double ACCEPTABLE_PITCH_DEVIATION = Math.toRadians(5);

    private Limelight3A camera;

    public void Setup(Limelight3A camera) {
        this.camera = camera;
        Globals.telemetry.addData("camera", camera);
        if (this.camera == null) return;
        this.camera.pipelineSwitch(1);
        this.camera.start();
    }

    public void UpdateYaw(double yaw) {
        if (this.camera == null) return;
        this.camera.updateRobotOrientation(yaw);
    }

    public void UpdatePosition(double swivelAngle) {

    }

    public LLResultTypes.FiducialResult GetAprilTagResult(int tagId) {
        if (this.camera == null) return null;
        LLResult result = this.camera.getLatestResult();
        for (LLResultTypes.FiducialResult tag : result.getFiducialResults()) {
            if (tag.getFiducialId() == tagId) {
                return tag;
            }
            Globals.packet.put("fps", tag.getRobotPoseFieldSpace().toString());
        }
        return null;
    }

    public Vector2 GetAprilTagPixelPosition(int tagId) {
        if (this.camera == null) return null;
        LLResultTypes.FiducialResult tag = this.GetAprilTagResult(tagId);
        if (tag != null)
            return new Vector2(tag.getTargetXPixels(), tag.getTargetYPixels());
        return new Vector2(0, 0);
    }

    public Pose3D GetPose() {
        if (this.camera == null) return null;
        LLResult result = this.camera.getLatestResult();
        for (LLResultTypes.FiducialResult tag : result.getFiducialResults()) {
            double myPitch = tag.getRobotPoseFieldSpace().getOrientation()
                    .getPitch(AngleUnit.RADIANS);
            if (Math.abs(myPitch) > ACCEPTABLE_PITCH_DEVIATION) {
                return null;
            }
        }
        return result.getBotpose_MT2();

//        LLResult result = this.camera.getLatestResult();
//        for (LLResultTypes.FiducialResult tag : result.getFiducialResults()) {
//            Globals.packet.put("fps " + tag.getFiducialId(), tag.getRobotPoseFieldSpace().toString());
//        }
//        return null;
    }

    public void Start() {}

    public void Update() {}

    public void Stop() {}
}
