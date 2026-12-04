package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.AnalogSensor;

public class Sonar {
    private AnalogInput sensor;

    public void Setup(AnalogInput _sensor) {
        this.sensor = _sensor;
    }

    public double GetDistance() {
        if (sensor == null) return -1;

        return sensor.getVoltage() / 3.3 * 512;
    }
}
