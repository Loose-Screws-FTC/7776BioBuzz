package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import com.qualcomm.robotcore.hardware.ColorSensor;

public class ColorSensors {
    ColorSensor sensor0;
    ColorSensor sensor1;
    ColorSensor sensor2;
    BallType sensor0BallType;
    BallType sensor1BallType;
    BallType sensor2BallType;

    public void Init(ColorSensor _sensor0, ColorSensor _sensor1, ColorSensor _sensor2) {
        this.sensor0 = _sensor0;
        this.sensor1 = _sensor1;
        this.sensor2 = _sensor2;
    }

    public void Update() {
//        Globals.telemetry.addData("ColorSensor0", this.sensor0.red() + " " + this.sensor0.green() + " " + this.sensor0.blue());
//        Globals.telemetry.addData("ColorSensor1", this.sensor1.red() + " " + this.sensor1.green() + " " + this.sensor1.blue());
//        Globals.telemetry.addData("ColorSensor2", this.sensor2.red() + " " + this.sensor2.green() + " " + this.sensor2.blue());
    }

    public boolean IsBallOnSensor(int sensorIndex) {
        ColorSensor sensor;
        switch (sensorIndex) {
            case 0:
                sensor = this.sensor0;
                break;
            case 1:
                sensor = this.sensor1;
                break;
            case 2:
                sensor = this.sensor2;
                break;
            default:
                return false;
        }

        int red = sensor.red();
        int green = sensor.green();
        int blue = sensor.blue();

        // Simple threshold to detect a ball based on color intensity
        return (red + green + blue) > 100; // Adjust the threshold as needed
    }
}
