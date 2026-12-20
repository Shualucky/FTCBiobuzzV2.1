package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import com.pedropathing.ivy.Scheduler;

import org.firstinspires.ftc.teamcode.subsystems.SubsystemManager;

@TeleOp(name = "Main TeleOp", group = "Competition")
@Disabled
public class MainTeleOp extends OpMode {

    private final SubsystemManager manager =
            new SubsystemManager();

    @Override
    public void init() {

        Scheduler.reset();

        // Register robot subsystems here.

        manager.init();

        telemetry.addData("Status", "Initialized");
        telemetry.update();
    }

    @Override
    public void start() {
        // Actions when START is pressed.
    }

    @Override
    public void loop() {

        // Driver controls will go here.

        Scheduler.execute();
        manager.update();

        telemetry.addData("Status", "Running");
        telemetry.update();
    }

    @Override
    public void stop() {
        Scheduler.reset();
        manager.stop();
    }
}