package org.firstinspires.ftc.teamcode.BioBuzz;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Auto", group = "Opmode")
public class Auto extends BioBuzzOpmode {
    // Called by the FTC framework when the op mode is initialized
    public void init() {
        Globals.opmodeType = OpmodeType.AUTO;

        this.Setup();
    }

    // Called by the FTC framework when the op mode is started
    public void start() {
        this.Start();
    }

    // Called by the FTC framework when the op mode is looping
    public void loop() {

        this.Update();
    }

    // Called by the FTC framework when the op mode is stopped
    public void stop() {
        this.Stop();
    }
}
