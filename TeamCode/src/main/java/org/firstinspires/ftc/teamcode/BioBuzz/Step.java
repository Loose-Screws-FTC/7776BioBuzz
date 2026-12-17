package org.firstinspires.ftc.teamcode.BioBuzz;

public interface Step {
    public void Start(OngoingSteps ongoing);
    public boolean Update(OngoingSteps ongoing);
    public void Stop(OngoingSteps ongoing);
}
