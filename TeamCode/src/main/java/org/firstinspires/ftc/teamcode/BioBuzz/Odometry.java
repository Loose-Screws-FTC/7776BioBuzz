package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

public class Odometry implements Component {
    private DcMotor pod0; // x at yaw 0
    private DcMotor pod1; // y at yaw 0
    private double pod0DistAwayFromCenter = 0.0;
    private double pod1DistAwayFromCenter = 0.0;
    private IMU imu;
    private double lastPod0 = 0;
    private double lastPod1 = 0;
    private YawPitchRollAngles angles = new YawPitchRollAngles(
            AngleUnit.RADIANS, 0, 0, 0, 0);

    public void Init(DcMotor _pod0, DcMotor _pod1, IMU _imu) {
        this.pod0 = _pod0;
        this.pod1 = _pod1;
        this.imu = _imu;

        this.pod0.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        this.pod1.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        this.pod0.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        this.pod1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void Start() {}

    private Position UpdatePosition(double d0, double d1, double dYaw, double yaw) {
        double robotAngle = -yaw;
        double tempX = d0 * Math.cos(robotAngle) - d1 * Math.sin(robotAngle);
        double tempY = d0 * Math.sin(robotAngle) + d1 * Math.cos(robotAngle);

        tempX += this.pod0DistAwayFromCenter * dYaw;
        tempY += this.pod1DistAwayFromCenter * dYaw;

        Position lastPosition = this.GetPosition();
        return new Position(
                DistanceUnit.MM,
                lastPosition.x + tempX, lastPosition.y + tempY, 0.0,
                0
        );
    }

    public void Update() {
//        double curr0 = this.pod0.getCurrentPosition();
//        double curr1 = this.pod1.getCurrentPosition();
        angles = this.imu.getRobotYawPitchRollAngles();
        double currYaw = angles.getYaw();
//
//        double d0 = curr0 - this.lastPod0;
//        double d1 = curr1 - this.lastPod1;
//        double dYaw = currYaw - Globals.getYaw();
//
//        Position position = this.UpdatePosition(d0, d1, dYaw, currYaw);
//
//        this.lastPod0 = curr0;
//        this.lastPod1 = curr1;
//
//        Globals.pose = new Pose3D(
//                position,
//                new YawPitchRollAngles(
//                        AngleUnit.RADIANS,
//                        currYaw, 0.0, 0.0,
//                        0
//                )
//        );
    }

    public Position GetPosition() {
        return Globals.pose.getPosition();
    }

    public double GetYaw() {
        return this.angles.getYaw();
    }

    public void Stop() {}
}
