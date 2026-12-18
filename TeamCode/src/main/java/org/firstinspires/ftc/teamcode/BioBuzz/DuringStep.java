package org.firstinspires.ftc.teamcode.BioBuzz;

import java.util.List;

public class DuringStep implements Step {
    private final Step governer;
    private final List<Step> others;

    public DuringStep(Step governor, List<Step> others) {
        this.governer = governor;
        this.others = others;
    }

    public static DuringStep Delay(double duration, Step other) {
        return new DuringStep(new DelayStep(duration), List.of(other));
    }

    public void Start(OngoingSteps ongoing) {
        ongoing.AddStep(this.governer);
        for (Step step : others) {
            ongoing.AddStep(step);
        }
    }

    public boolean Update(OngoingSteps ongoing) {
        return !ongoing.IsCompleted(this.governer);
    }

    public void Stop(OngoingSteps ongoing) {
        ongoing.Terminate(governer);
        for (Step step : this.others) {
            ongoing.Terminate(step);
        }
    }
}
