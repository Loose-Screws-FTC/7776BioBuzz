package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import java.util.List;

public class Limelight implements Component {
    private Limelight3A camera;

    public void Setup(Limelight3A camera) {
        this.camera = camera;
        if (this.camera == null) return;
        this.camera.pipelineSwitch(1);
        this.camera.start();
    }

    public LLResultTypes.FiducialResult GetAprilTagResult(int tagId) {
        if (this.camera == null) return null;
        LLResult result = this.camera.getLatestResult();
        for (LLResultTypes.FiducialResult tag : result.getFiducialResults()) {
            if (tag.getFiducialId() == tagId) {
                return tag;
            }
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

    public void Update() {

    }

    public void Stop() {}
}
