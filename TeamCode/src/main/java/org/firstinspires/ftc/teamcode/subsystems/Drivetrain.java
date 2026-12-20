package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.follower.Follower;

public class Drivetrain implements Subsystem {

    private final Follower follower;

    public Drivetrain(Follower follower) {
        if (follower == null) {
            throw new IllegalArgumentException(
                    "Follower is not configured"
            );
        }

        this.follower = follower;
    }

    @Override
    public void init() {
        follower.stop();
    }

    @Override
    public void update() {
        follower.update();
    }

    @Override
    public void stop() {
        follower.stop();
        follower.update();
    }

    public boolean isBusy() {
        return follower.isBusy();
    }

    public Follower getFollower() {
        return follower;
    }
}