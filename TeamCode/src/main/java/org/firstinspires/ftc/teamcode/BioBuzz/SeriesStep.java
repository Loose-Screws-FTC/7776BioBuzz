package org.firstinspires.ftc.teamcode.BioBuzz;

import java.util.List;
import java.util.Queue;

public class SeriesStep implements Step {
    private Step current;
    private final Queue<Step> steps;

    public SeriesStep(Queue<Step> steps) {
        this.current = steps.remove();
        this.steps = steps;
    }

    public void Start(OngoingSteps ongoing) {
        ongoing.AddStep(this.current);
    }

    public boolean Update(OngoingSteps ongoing) {
        if (ongoing.IsCompleted(this.current)) {
            this.current = this.steps.poll();
            if (this.current == null) return false;
            ongoing.AddStep(this.current);
        }
        return true;
    }

    public void Stop(OngoingSteps ongoing) {
        ongoing.Terminate(this.current);
    }
}
