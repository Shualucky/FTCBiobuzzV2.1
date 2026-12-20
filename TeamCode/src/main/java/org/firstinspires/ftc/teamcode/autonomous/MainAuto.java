package org.firstinspires.ftc.teamcode.autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import com.pedropathing.ivy.Scheduler;

import org.firstinspires.ftc.teamcode.fsm.StateMachine;
import org.firstinspires.ftc.teamcode.subsystems.SubsystemManager;

@Autonomous(name = "Main Auto", group = "Competition")
@Disabled
public class MainAuto extends OpMode {

    public enum AutoState {
        READY,
        RUNNING,
        COMPLETE
    }

    private final StateMachine<AutoState> fsm =
            new StateMachine<>(AutoState.READY);

    private final SubsystemManager manager =
            new SubsystemManager();

    @Override
    public void init() {
        Scheduler.reset();

        // Register subsystems here.
        // Initialize Pedro Pathing later.

        manager.init();

        telemetry.addData("Status", "Initialized");
        telemetry.update();
    }

    @Override
    public void start() {
        fsm.transitionTo(AutoState.RUNNING);

        // Schedule Ivy autonomous routine here.
    }

    @Override
    public void loop() {

        Scheduler.execute();
        manager.update();

        switch (fsm.getState()) {

            case READY:
                break;

            case RUNNING:
                // Future autonomous routine.
                break;

            case COMPLETE:
                break;
        }

        telemetry.addData("Auto State", fsm.getState());
        telemetry.addData("State Time", fsm.getStateTime());
        telemetry.update();
    }

    @Override
    public void stop() {
        Scheduler.reset();
        manager.stop();
    }
}