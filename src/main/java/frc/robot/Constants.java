// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.controller.SimpleMotorFeedforward;
import frc.fridowpi.motors.utils.FeedForwardValues;
import frc.fridowpi.motors.utils.PidValues;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class Joystick {
    public static final int kDriverControllerPort = 0;
  }

  public static final class Shooter {
    /*
     * TODO:
     * - Set feeder ID
     */
    public static final int feederMotorId = 22;
    public static final int shooterLeftMotorId = 20;
    public static final int shooterRightMotorId = 21;

    public static final double feederMotorSpeed = 0.5;
    public static final double shootLeftSpeed =1.0;
    public static final double shootRightSpeed =1.0;

    public static final double intakefeederMotorSpeed = -0.1;
    public static final double intakeLeftSpeed =-0.5;
    public static final double intakeRightSpeed =-0.5;

    public static final double currentLoaded = 30;

    public static final double ShootSpeedRPM = 3000;



    public static final PidValues velocityPidShooter = new PidValues(0.00067, 0,0);
    public static final FeedForwardValues velocityffShooter = new FeedForwardValues(0.15, 0.002);

  }

  public static final class Climber {
    
    public static final int releaseMotorId = 1;
    public static final int ratchetMotorId = 30;

  }

  public static final class SwerveSubsystem {
        public static final double maxSpeed = 1; //vorher 4.9
        public static final double moduleXoffset = 0.262;
        public static final double moduleYoffset = 0.262;
        public static final double maxTurnSpeed = 1;// Math.hypot(moduleXoffset, moduleYoffset) * maxSpeed / vorher 10
                                                     // (Math.PI *
                                                     // 2); // rps
        public static final boolean oldTurnSystem = true;
        public static final SimpleMotorFeedforward feedforward = new SimpleMotorFeedforward(0.001, 2.2, 0); //ks vorher 0.15

    }

}
