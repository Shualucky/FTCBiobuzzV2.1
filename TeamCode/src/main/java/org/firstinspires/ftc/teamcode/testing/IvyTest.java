package org.firstinspires.ftc.teamcode.testing;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.subsystems.SimulatedIntake;
import org.firstinspires.ftc.teamcode.subsystems.SubsystemManager;

import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;

@TeleOp(name = "Ivy Test", group = "Testing")
public class IvyTest extends OpMode {

    private final SubsystemManager manager =
            new SubsystemManager();

    private final SimulatedIntake intake =
            new SimulatedIntake();

    private Command routine;

    @Override
    public void init() {

        Scheduler.reset();

        manager.register(intake);
        manager.init();

        routine = sequential(
                instant(intake::startIntake),
                waitUntil(() -> intake.getState()
                        == SimulatedIntake.State.COMPLETE),
                waitMs(1000),
                instant(intake::stop)
        );
    }

    @Override
    public void start() {
        Scheduler.schedule(routine);
    }

    @Override
    public void loop() {

        manager.update();
        Scheduler.execute();

        telemetry.addData("Intake State", intake.getState());
        telemetry.update();
    }

    @Override
    public void stop() {
        Scheduler.reset();
        manager.stop();
    }
}