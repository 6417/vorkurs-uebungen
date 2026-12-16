package frc.robot;

import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.Drive1m;
import frc.robot.commands.FeederCommand;
import frc.robot.commands.FeederIntakeCommand;
import frc.robot.commands.ShootCommand;
import frc.robot.commands.SpeedCommand;
import frc.robot.commands.IntakeCommand;

public class Controls {

    public CommandXboxController driveController;

    public Controls() {
        // Initialize all joysticks
        driveController = new CommandXboxController(Constants.Joystick.kDriverControllerPort);

        // Bind buttons to joysticks
        driveController.leftTrigger().whileTrue(new SpeedCommand());
        driveController.rightTrigger().whileTrue(new FeederCommand());
        driveController.leftBumper().whileTrue(new IntakeCommand());
        driveController.rightBumper().whileTrue(new FeederIntakeCommand());

        driveController.y().whileTrue(new Drive1m());
    }

    public double[] getJoystickAxesFromDriveJoystick() {
        double[] joystickAxes = {
                        driveController.getLeftX(),
                        driveController.getLeftY(),
                        driveController.getRightX(),
                        driveController.getRightY()
        };
        for (int i = 0; i < joystickAxes.length; i++) {
                if (Math.abs(joystickAxes[i]) < 0.1) { //vorher 0.02
                        joystickAxes[i] = 0.0;
                }
                joystickAxes[i] *= 1.0;
        }

        joystickAxes[2] *= 1.0;
        return joystickAxes;
}

}