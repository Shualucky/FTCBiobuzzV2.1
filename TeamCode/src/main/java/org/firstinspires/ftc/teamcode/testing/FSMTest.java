package org.firstinspires.ftc.teamcode.testing;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.SubsystemManager;
import org.firstinspires.ftc.teamcode.subsystems.SimulatedIntake;

@TeleOp(name = "FSM Test", group = "Testing")
public class FSMTest extends OpMode {

    private final SubsystemManager manager =
            new SubsystemManager();

    private final SimulatedIntake intake =
            new SimulatedIntake();

    private boolean previousA = false;

    @Override
    public void init() {
        manager.register(intake);
        manager.init();
    }

    @Override
    public void loop() {

        if (gamepad1.a && !previousA) {
            intake.startIntake();
        }

        if (gamepad1.b) {
            intake.stop();
        }

        manager.update();

        telemetry.addData("Intake State", intake.getState());
        telemetry.update();

        previousA = gamepad1.a;
    }

    @Override
    public void stop() {
        manager.stop();
    }
}