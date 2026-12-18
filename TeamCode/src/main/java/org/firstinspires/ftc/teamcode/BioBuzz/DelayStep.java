package org.firstinspires.ftc.teamcode.BioBuzz;

public class DelayStep implements Step {
    private final double delay;
    private double start = Double.NaN;

    public DelayStep(double delay) {
        this.delay = delay;
    }

    public void Start(OngoingSteps ongoing) {
        this.start = Globals.now;
    }

    public boolean Update(OngoingSteps ongoing) {
        return Globals.now < this.start + delay;
    }

    public void Stop(OngoingSteps ongoing) {}
}
