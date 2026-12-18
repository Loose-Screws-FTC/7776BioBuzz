package org.firstinspires.ftc.teamcode.BioBuzz;

import java.util.function.Function;

public class LambdaStep implements Step {
     Function<OngoingSteps, Boolean> fn;

    public LambdaStep(Function<OngoingSteps, Boolean> fn) {
        this.fn = fn;
    }

    public void Start(OngoingSteps ongoing) {}

    public boolean Update(OngoingSteps ongoing) {
        return this.fn.apply(ongoing);
    }

    public void Stop(OngoingSteps ongoing) {}
}
