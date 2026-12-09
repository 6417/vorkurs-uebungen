package frc.robot.subsystems;

import org.littletonrobotics.junction.Logger;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Shooter extends SubsystemBase{
    private SparkMax shooterMotor;
    private SparkMax angleMotor;
    private SparkMax feederMotor;

    public Shooter() {
        shooterMotor = new SparkMax(Constants.Shooter.ShooterMotor.id, MotorType.kBrushless);

        SparkMaxConfig shooterConfig = new SparkMaxConfig();
        shooterConfig.apply(SparkMaxConfig.Presets.REV_NEO);
        shooterMotor.configure(shooterConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
        shooterConfig.closedLoop.p(Constants.Shooter.ShooterMotor.kP);
        shooterConfig.closedLoop.feedForward.kV(Constants.Shooter.ShooterMotor.kV);
        shooterConfig.closedLoop.i(Constants.Shooter.ShooterMotor.kV);
        shooterConfig.closedLoop.feedForward.kS(Constants.Shooter.ShooterMotor.kS);
        shooterConfig.closedLoop.d(Constants.Shooter.ShooterMotor.kS);
    
        angleMotor = new SparkMax(Constants.Shooter.AngleMotor.id, MotorType.kBrushless);

        SparkMaxConfig angleConfig = new SparkMaxConfig();
        angleConfig.apply(SparkMaxConfig.Presets.REV_NEO);
        angleMotor.configure(angleConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
        angleConfig.closedLoop.p(Constants.Shooter.AngleMotor.kP);
        angleConfig.closedLoop.feedForward.kS(Constants.Shooter.AngleMotor.kS);
        angleConfig.closedLoop.d(Constants.Shooter.AngleMotor.kS);
        angleConfig.softLimit.forwardSoftLimit(Constants.Shooter.AngleMotor.maxPos);
        angleConfig.softLimit.forwardSoftLimitEnabled(true);
        angleConfig.softLimit.reverseSoftLimit(Constants.Shooter.AngleMotor.minPos);
        angleConfig.softLimit.reverseSoftLimitEnabled(true);




        feederMotor = new SparkMax(Constants.Shooter.FeederMotor.id, MotorType.kBrushless);

        SparkMaxConfig feederConfig = new SparkMaxConfig();
        feederConfig.apply(SparkMaxConfig.Presets.REV_NEO);

        feederConfig.smartCurrentLimit(40, 30);
        feederMotor.configure(feederConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
    }

    public void setShootAngle(double pos) {
        if(pos < Constants.Shooter.AngleMotor.minPos)
            pos = Constants.Shooter.AngleMotor.minPos;
        else if(pos > Constants.Shooter.AngleMotor.maxPos)
            pos = Constants.Shooter.AngleMotor.maxPos;
        
        angleMotor.getClosedLoopController().setSetpoint(pos, ControlType.kPosition);
    }
    public void setShooterRPM(double rpm){
        shooterMotor.getClosedLoopController().setSetpoint(rpm,ControlType.kVelocity);
    }

    public void setAngleVelocity(double velo) {
        angleMotor.set(velo);
    

    public boolean getLimitSwitch() {
        return angleMotor.getForwardLimitSwitch().isPressed();
    }

    public void stopAngle() {
        angleMotor.stopMotor();
    }

    public void setShootSpeed(double speed) {
        shooterMotor.set(speed);
    }
    
    public void setFeederSpeed(double speed) {
        feederMotor.set(speed);
    }

    public void stopShooter() {
        shooterMotor.stopMotor();
    }
    
    public void stopFeeder() {
        feederMotor.stopMotor();
    }

    public double getShootSpeed() {
        return shooterMotor.getEncoder().getVelocity();
    }

    @Override
    public void periodic() {
        /*
         * TODO:
         * Log the Angle Position
         */
        Logger.recordOutput("Shooter Speed", shooterMotor.getEncoder().getVelocity());
        Logger.recordOutput("Shooting ampere", shooterMotor.getOutputCurrent());
        Logger.recordOutput("Shooting angle", angleMotor.getEncoder().getPosition());
        Logger.recordOutput("Feeder Speed", feederMotor.getEncoder().getVelocity());
        Logger.recordOutput("Feeder ampere", feederMotor.getOutputCurrent());
        Logger.recordOutput("limitSwitch", getLimitSwitch());
    }
}
