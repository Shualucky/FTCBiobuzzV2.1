package org.firstinspires.ftc.teamcode.subsystems;

import org.firstinspires.ftc.teamcode.fsm.StateMachine;

public class SimulatedIntake implements Subsystem {

    public enum State {
        IDLE,
        INTAKING,
        COMPLETE
    }

    private final StateMachine<State> fsm =
            new StateMachine<>(State.IDLE);

    @Override
    public void init() {
        fsm.transitionTo(State.IDLE);
    }

    @Override
    public void update() {

        switch (fsm.getState()) {

            case IDLE:
                break;

            case INTAKING:
                if (fsm.getStateTime() >= 2.0) {
                    fsm.transitionTo(State.COMPLETE);
                }
                break;

            case COMPLETE:
                break;
        }
    }

    public void startIntake() {
        fsm.transitionTo(State.INTAKING);
    }

    public State getState() {
        return fsm.getState();
    }

    @Override
    public void stop() {
        fsm.transitionTo(State.IDLE);
    }
}