package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

public class RobotHardware {

    private final HardwareMap hardwareMap;
    private Drivetrain drivetrain;

    public RobotHardware(HardwareMap hardwareMap) {
        this.hardwareMap = hardwareMap;
    }

    public Drivetrain initializeDrivetrain() {
        if (drivetrain == null) {
            drivetrain = new Drivetrain(
                    Constants.create(hardwareMap)
            );
        }

        return drivetrain;
    }

    public HardwareMap getHardwareMap() {
        return hardwareMap;
    }
}