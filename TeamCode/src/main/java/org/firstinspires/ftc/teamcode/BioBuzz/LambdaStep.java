package org.firstinspires.ftc.teamcode.BioBuzz;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;

public class LambdaStep implements Step {
     Function<OngoingSteps, Boolean> fn;

    public LambdaStep(Function<OngoingSteps, Boolean> fn) {
        this.fn = fn;
    }

    public LambdaStep(Consumer<OngoingSteps> inner) {
        this.fn = (steps) -> {
            inner.accept(steps);
            return false;
        };
    }

    public LambdaStep(BooleanSupplier inner) {
        this.fn = (steps) -> inner.getAsBoolean();
    }

    public LambdaStep(Runnable inner) {
        this.fn = (steps) -> {
            inner.run();
            return false;
        };
    }

    public void Start(OngoingSteps ongoing) {}

    public boolean Update(OngoingSteps ongoing) {
        return this.fn.apply(ongoing);
    }

    public void Stop(OngoingSteps ongoing) {}
}
