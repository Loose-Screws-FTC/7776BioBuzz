package org.firstinspires.ftc.teamcode.BioBuzz;

import java.util.List;

public class ParallelStep implements Step {
    private final List<Step> steps;

    public ParallelStep(List<Step> steps) {
        this.steps = steps;
    }

    public void Start(OngoingSteps ongoing) {
        for (Step step : this.steps) {
            ongoing.AddStep(step);
        }
    }

    public boolean Update(OngoingSteps ongoing) {
        for (Step step : this.steps) {
            if (!ongoing.IsCompleted(step)) return true;
        }
        return false;
    }

    public void Stop(OngoingSteps ongoing) {
        for (Step step : this.steps) {
            ongoing.Terminate(step);
        }
    }
}
