package org.firstinspires.ftc.teamcode.subsystems;

import java.util.ArrayList;
import java.util.List;

public class SubsystemManager {

    private final List<Subsystem> subsystems = new ArrayList<>();

    public void register(Subsystem subsystem) {
        subsystems.add(subsystem);
    }

    public void init() {
        for (Subsystem subsystem : subsystems) {
            subsystem.init();
        }
    }

    public void update() {
        for (Subsystem subsystem : subsystems) {
            subsystem.update();
        }
    }

    public void stop() {
        for (Subsystem subsystem : subsystems) {
            subsystem.stop();
        }
    }
}