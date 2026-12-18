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
        this.inProgress.add(step);
    }

    public boolean IsInProgress(Step step) {
        return this.inProgress.contains(step);
    }

    public boolean IsCompleted(Step step) {
        return this.completed.contains(step);
    }

    public void Terminate(Step step) {
        if (this.inProgress.remove(step)) {
            this.completed.add(step);
            step.Stop(this);
        }
    }
}
