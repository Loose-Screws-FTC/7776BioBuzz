package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;

@Config
public class Limelight implements Component {
    public static double SwivelOffset = 55.835;
    public static double Z_ALLOWED_MARGIN = 60.0;

    private Limelight3A camera;

    public void Setup(Limelight3A camera) {
        this.camera = camera;
        Globals.telemetry.addData("camera", camera);
        if (this.camera == null) return;
        if (!this.camera.pipelineSwitch(0)) {
            throw new HardwareException("pipeline switch failed");
        }
        this.camera.start();
    }

    public void UpdateAngle(double swivel) {
        if (this.camera == null) return;
//        this.swivelYaw = swivel;
//        this.camera.updateRobotOrientation(base + swivel);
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
//        for (LLResultTypes.FiducialResult tag : result.getFiducialResults()) {
//            double myPitch = tag.get().getOrientation()
//                    .getPitch(AngleUnit.RADIANS);
//            Globals.packet.put("myPose " + tag.getFiducialId(), tag.getRobotPoseFieldSpace());
//            if (Math.abs(myPitch) > ACCEPTABLE_PITCH_DEVIATION) {
//                return null;
//            }
//        }
//        Globals.packet.put("poseMT", result.getBotpose());
//        Globals.packet.put("poseMT2", result.getBotpose_MT2());
        LLResult result = this.camera.getLatestResult();
        Pose3D pose = result.getBotpose();
        Position position = pose.getPosition().toUnit(DistanceUnit.MM);
        Globals.packet.put("MTpos", position);
        if (Math.abs(position.z) > Z_ALLOWED_MARGIN) return null;
        if (position.x == 0 && position.y == 0) return null;
        double yaw = Globals.getYaw();
        return new Pose3D(Utils.Pos2D(
                position.x + SwivelOffset * Math.cos(yaw),
                position.y + SwivelOffset * Math.sin(yaw)
        ), Globals.pose.getOrientation());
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
