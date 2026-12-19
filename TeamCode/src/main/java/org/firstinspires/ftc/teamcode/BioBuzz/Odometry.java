package org.firstinspires.ftc.teamcode.BioBuzz;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

@Config
public class Odometry implements Component {
    public static boolean ENABLE_ODOMETRY = false;
    public static double pod0DistAwayFromCenter = 0.0; // 6 inches off
    public static double pod1DistAwayFromCenter = 0.0; // 1.75 inches off
    public static double podMMPerTick = (Math.PI * 48.0) / 8192.0;
    private DcMotor pod0; // x at yaw 0
    private DcMotor pod1; // y at yaw 0
    private IMU imu;
    private double lastPod0 = 0;
    private double lastPod1 = 0;
    public static double yawOffset = 0;

    public void Init(DcMotor _pod0, DcMotor _pod1, IMU _imu) {
        this.pod0 = _pod0;
        this.pod1 = _pod1;
        this.imu = _imu;

        this.pod0.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        this.pod1.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        this.pod0.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        this.pod1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        yawOffset = 0;
    }

    public void Start() {}

    private Position UpdatePosition(double t0, double t1, double dYaw, double yaw) {
        double robotAngle = -yaw;
        double d0 = t0 * podMMPerTick;
        double d1 = t1 * podMMPerTick;
        double tempX = d0 * Math.cos(robotAngle) - d1 * Math.sin(robotAngle);
        double tempY = d0 * Math.sin(robotAngle) + d1 * Math.cos(robotAngle);

        tempX += this.pod0DistAwayFromCenter * dYaw;
        tempY += this.pod1DistAwayFromCenter * dYaw;

        Position lastPosition = Globals.pose.getPosition();
        return Utils.Pos2D(
                lastPosition.x + tempX, lastPosition.y + tempY
        );
    }

    public void Update() {
        double curr0 = this.pod0.getCurrentPosition();
        double curr1 = this.pod1.getCurrentPosition();
        YawPitchRollAngles angles = this.imu.getRobotYawPitchRollAngles();
        double rawYaw = angles.getYaw(AngleUnit.RADIANS);
        double currYaw = AngleUnit.normalizeRadians(rawYaw + yawOffset);

        double t0 = curr0 - this.lastPod0;
        double t1 = curr1 - this.lastPod1;
        double dYaw = currYaw - Globals.getYaw();

        Position position = Globals.pose.getPosition();
        if (ENABLE_ODOMETRY) {
            position = this.UpdatePosition(t0, t1, dYaw, currYaw);
        }

        this.lastPod0 = curr0;
        this.lastPod1 = curr1;

        Globals.pose = new Pose3D(
                position,
                Utils.YawAngles(currYaw)
        );
    }

    public void SetYawOffset(double offset) {
        yawOffset = offset;
    }

    public void Stop() {}
}
