package frc.robot.commands;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Transform2d;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.RobotContainer;

/** An example command that uses an example subsystem. */
public class Drive1m extends Command {
    private Command pathCommand;

  public Drive1m() {
    //addRequirements(RobotContainer.shooterSubsystem);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    RobotContainer.drive.setAutomatedControl();
        Pose2d robotPose = RobotContainer.drive.getPose();
        Pose2d targetPose = robotPose.plus(new Transform2d(1.0, 0.0, new Rotation2d()));
        pathCommand = RobotContainer.drive.driveToPose(targetPose);
        pathCommand.initialize();

  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
        if (pathCommand != null) {
            pathCommand.execute();
        }
    
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
        if (pathCommand != null) {
            pathCommand.end(interrupted);
        }
        RobotContainer.drive.setOperatorControl();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
        return pathCommand != null && pathCommand.isFinished();
    //return false;
  }
}