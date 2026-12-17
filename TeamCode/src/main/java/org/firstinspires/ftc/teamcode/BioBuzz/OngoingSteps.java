package org.firstinspires.ftc.teamcode.BioBuzz;

import java.util.HashSet;
import java.util.Set;

public class OngoingSteps implements Component {
    Set<Step> inProgress = new HashSet<>();
    Set<Step> completed = new HashSet<>();

    public void Start() {}

    public void Update() {
        for (Step step : new HashSet<>(inProgress)) {
            if (!step.Update(this)) {
                step.Stop(this);
                this.inProgress.remove(step);
                this.completed.add(step);
            }
        }
    }

    public void Stop() {
        for (Step step : inProgress) {
            step.Stop(this);
        }
    }

    public void AddStep(Step step) {
        step.Start(this);
        this.inProgress.add(step)
    }
}
