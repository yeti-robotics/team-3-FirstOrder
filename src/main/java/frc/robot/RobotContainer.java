// Copyright (c) FIRST and other WPILib contributors.

// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.Degrees;

import edu.wpi.first.wpilibj.DriverStation;
import com.ctre.phoenix6.swerve.SwerveModuleConstants;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.constants.Constants;
import frc.robot.subsystems.ShooterIO;
import frc.robot.subsystems.climber.ClimberIO;
import frc.robot.subsystems.climber.ClimberIOTalonFX;
import frc.robot.subsystems.climber.ClimberSubsystem;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.drive.GyroIO;
import frc.robot.subsystems.drive.GyroIOPigeon2;
import frc.robot.subsystems.drive.ModuleIO;
import frc.robot.subsystems.drive.ModuleIOSim;
import frc.robot.subsystems.drive.ModuleIOTalonFX;
import frc.robot.subsystems.intake.IntakeIO;
import frc.robot.subsystems.intake.IntakeIOSim;
import frc.robot.subsystems.intake.IntakeSubsystem;
import frc.robot.subsystems.shooter.ShooterIOTalonFX;
import frc.robot.subsystems.shooter.ShooterSubsystem;
import org.littletonrobotics.junction.Logger;

public class RobotContainer {

    public final ShooterSubsystem shooter;
    public final IntakeSubsystem intake;
    public final ClimberSubsystem climber;
    public final Drive drivetrain;

    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {
        switch (Constants.currentMode) {
            case REAL:
                drivetrain =
                        new Drive(
                                new GyroIOPigeon2(),
                                new ModuleIOTalonFX(TunerConstants.FrontLeft),
                                new ModuleIOTalonFX(TunerConstants.FrontRight),
                                new ModuleIOTalonFX(TunerConstants.BackLeft),
                                new ModuleIOTalonFX(TunerConstants.BackRight));
                shooter = new ShooterSubsystem(new ShooterIOTalonFX());
                intake = new IntakeSubsystem(new IntakeIOSim());
                climber = new ClimberSubsystem(new ClimberIOTalonFX());

                break;
            case SIM:
                drivetrain =
                        new Drive(
                                new GyroIOPigeon2(),
                                new ModuleIOSim(TunerConstants.FrontLeft),
                                new ModuleIOSim(TunerConstants.FrontRight),
                                new ModuleIOSim(TunerConstants.BackLeft),
                                new ModuleIOSim(TunerConstants.BackRight));
                shooter = new ShooterSubsystem(new ShooterIOTalonFX());
                intake = new IntakeSubsystem(new IntakeIOSim());
                climber = new ClimberSubsystem(new ClimberIOTalonFX());
                break;
            default:
                drivetrain =
                        new Drive(
                                new GyroIO() {},
                                new ModuleIO() {},
                                new ModuleIO() {},
                                new ModuleIO() {},
                                new ModuleIO() {});
                shooter = new ShooterSubsystem(new ShooterIO() {});
                intake = new IntakeSubsystem(new IntakeIO() {});
                climber = new ClimberSubsystem(new ClimberIO() {});
                break;
        }

        configureBindings();
    }

    private final CommandXboxController controller =
            new CommandXboxController(Constants.PRIMARY_CONTROLLER_PORT);

    /**
     * Use this method to define your trigger->command mappings. Triggers can be created via the
     * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
     * predicate, or via the named factories in {@link
     * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
     * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
     * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
     * joysticks}.
     */
    private void configureBindings() {
        drivetrain.setDefaultCommand(
                new edu.wpi.first.wpilibj2.command.RunCommand(
                        () -> {
                            double vx =
                                    -controller.getLeftY()
                                            * drivetrain.getMaxLinearSpeedMetersPerSec();
                            double vy =
                                    -controller.getLeftX()
                                            * drivetrain.getMaxLinearSpeedMetersPerSec();
                            double omega =
                                    -controller.getRightX()
                                            * drivetrain.getMaxAngularSpeedRadPerSec();
                            drivetrain.runVelocity(
                                    new edu.wpi.first.math.kinematics.ChassisSpeeds(vx, vy, omega));
                        },
                        drivetrain));
        controller.rightTrigger().whileTrue(shooter.setShooter(10, 10));

        controller.leftBumper().whileTrue(intake.moveToPositionAndSpin(Degrees.of(90), 10));

        controller.rightBumper().whileTrue(intake.moveToPositionAndSpin(Degrees.of(0), 0));

        controller.y().whileTrue(intake.spinManual(-10));

        controller.a().onTrue(climber.moveToPosition(1));
    }

    /**
     * Use this to pass the autonomous command to the main {@link Robot} class.
     *
     * @return the command to run in autonomous
     */
    public Command getAutonomousCommand() {
        return null;
    }

    // Simulation hooks
    public void simulationInit() {
        // nothing for now
    }

    public void simulationPeriodic() {
        Logger.recordOutput("Drive/Pose", drivetrain.getPose());
        Logger.recordOutput("Robot/Mode", Constants.currentMode.toString());
        Logger.recordOutput("Robot/Disabled", DriverStation.isDisabled());
    }
}
