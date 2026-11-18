package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.RobotContainer;

public class SpeedCommand extends Command{
    private double goalVelocity;

    public SpeedCommand(double _goalVelocity) {
    }
    @Override
    public void initialize() {
        RobotContainer.shooter.setShootSpeed(0.5/Constants.Shooter.ShooterMotor.ShootspeedRPM*goalVelocity);
    }

    @Override
    public void execute() {
        RobotContainer.shooter.getShootSpeed();
        if (goalVelocity > RobotContainer.shooter.getShootSpeed()) {
            
        }
    }

    @Override
    public void end(boolean interrupted) {
        RobotContainer.shooter.stopShooter();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}