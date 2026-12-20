package org.firstinspires.ftc.teamcode.fsm;

public class StateMachine<S extends Enum<S>> {

    private S currentState;
    private S previousState;
    private long stateStartTime;

    public StateMachine(S initialState) {
        currentState = initialState;
        stateStartTime = System.nanoTime();
    }

    public void transitionTo(S newState) {
        if (currentState != newState) {
            previousState = currentState;
            currentState = newState;
            stateStartTime = System.nanoTime();
        }
    }

    public S getState() {
        return currentState;
    }

    public S getPreviousState() {
        return previousState;
    }

    public boolean isState(S state) {
        return currentState == state;
    }

    public double getStateTime() {
        return (System.nanoTime() - stateStartTime) / 1e9;
    }
}