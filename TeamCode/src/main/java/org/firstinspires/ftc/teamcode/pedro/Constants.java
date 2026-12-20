package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.follower.Follower;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {

    // Drivetrain configuration
    public static MecanumConfig drivetrainConfig = null;

    // Pinpoint configuration
    public static PinpointConfig localizerConfig = null;

    // Path-following configuration
    public static ForesightConfig foresightConfig = null;

    // Create the Pedro follower
    public static Follower create(HardwareMap h) {
        throw new IllegalStateException(
                "Pedro Pathing has not been configured yet."
        );
    }
}