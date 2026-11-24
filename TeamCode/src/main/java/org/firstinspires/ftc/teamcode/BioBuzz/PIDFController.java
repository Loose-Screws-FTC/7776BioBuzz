package org.firstinspires.ftc.teamcode.BioBuzz.teleop;

import java.util.ArrayDeque;
import java.util.function.DoubleConsumer;
import java.util.function.DoubleSupplier;

public class PIDFController {
    public double P = 0;
    public double I = 0;
    public double D = 0;
    public double F = 0;
    public double differentiationPeriod = 0.05;
    private final DoubleSupplier get;
    private final DoubleConsumer set;
    private double time = 0;
    private double target = 0;

    private static class TimeRecord {
        public double time;
        public double value;

        public TimeRecord(double time, double value) {
            this.time = time;
            this.value = value;
        }
    }

    private final ArrayDeque<TimeRecord> pastValues = new ArrayDeque<>();

    private double accumulator = 0;

    public PIDFController(double P, double I, double D, double F,
                          DoubleSupplier get, DoubleConsumer set) {
        this.P = P;
        this.I = I;
        this.D = D;
        this.F = F;
        this.get = get;
        this.set = set;
    }

    public void Reset() {
        this.accumulator = 0;
    }

    public void SetTarget(double target) {
        Reset();
        this.target = target;
    }

    public double GetTarget() {
        return this.target;
    }

    public double GetDerivative() {
        while (true) {
            if (this.pastValues.size() < 2) {
                return 0;
            } else if (this.pastValues.getFirst().time + differentiationPeriod >= time) {
                break;
            }
            this.pastValues.removeFirst();
        }
        TimeRecord current = this.pastValues.getLast();
        TimeRecord old = this.pastValues.getFirst();
        return (current.value - old.value) / (current.time - old.time);
    }

    public void Update(double dt) {
        time += dt;
        double value = this.get.getAsDouble();
        this.pastValues.addLast(new TimeRecord(time, value));
        double error = value - this.target;
        this.accumulator += error * dt;
        double power = this.P * error
                + this.I * this.accumulator
                + this.D * GetDerivative()
                + this.F;
        this.set.accept(power);
    }
}
