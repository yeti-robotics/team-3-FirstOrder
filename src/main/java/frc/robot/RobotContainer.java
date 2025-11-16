// Copyright (c) FIRST and other WPILib contributors.

// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.Degrees;
import static frc.robot.constants.Constants.Mode.REAL;

import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.swerve.SwerveModuleConstants;
import com.fasterxml.jackson.databind.ser.std.StdKeySerializers;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.constants.Constants;
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.ShooterIO;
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
import frc.robot.util.sim.Mechanisms;
import org.littletonrobotics.junction.Logger;
import frc.robot.constants.Constants;
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.ShooterIO;
import frc.robot.subsystems.climber.ClimberIO;
import frc.robot.subsystems.climber.ClimberIOTalonFX;
import frc.robot.subsystems.climber.ClimberSubsystem;
import frc.robot.subsystems.drive.*;
import frc.robot.subsystems.intake.IntakeIO;
import frc.robot.subsystems.intake.IntakeIOSim;
import frc.robot.subsystems.intake.IntakeSubsystem;
import frc.robot.subsystems.shooter.ShooterConfigTalonFXReal;
import frc.robot.subsystems.shooter.ShooterIOTalonFX;
import frc.robot.subsystems.shooter.ShooterSubsystem;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {

    CommandXboxController primary;
    public final ShooterSubsystem shooter;
    public final IntakeSubsystem intake;
    public final ClimberSubsystem climber;
    public final Drive drivetrain;
    private final Mechanisms mechanisms;

    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {
        switch(Constants.currentMode) {
            case REAL:
                drivetrain = new Drive(new GyroIOPigeon2(), new ModuleIOTalonFX(new SwerveModuleConstants<>()),
                        new ModuleIOTalonFX(new SwerveModuleConstants<>()),
                        new ModuleIOTalonFX(new SwerveModuleConstants<>()),
                        new ModuleIOTalonFX(new SwerveModuleConstants<>()));
                shooter = new ShooterSubsystem(new ShooterIOTalonFX());
                intake = new IntakeSubsystem(new IntakeIOSim());
                climber = new ClimberSubsystem(new ClimberIOTalonFX());
                break;
            case SIM:
                drivetrain = new Drive(new GyroIOPigeon2(), new ModuleIOSim(new SwerveModuleConstants<>()),
                        new ModuleIOSim(new SwerveModuleConstants<>()),
                        new ModuleIOSim(new SwerveModuleConstants<>()),
                        new ModuleIOSim(new SwerveModuleConstants<>()));
                shooter = new ShooterSubsystem(new ShooterIOTalonFX());
                intake = new IntakeSubsystem(new IntakeIOSim());
                climber = new ClimberSubsystem(new ClimberIOTalonFX());
                break;
            default:
                drivetrain = new Drive(new GyroIO() {}, new ModuleIO() {},
                        new ModuleIO() {},
                        new ModuleIO() {},
                        new ModuleIO() {});
                shooter = new ShooterSubsystem(new ShooterIO() {
                });
                intake = new IntakeSubsystem(new IntakeIO() {
                });
                climber = new ClimberSubsystem(new ClimberIO() {
                });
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
                            double vx = -controller.getLeftY() * drivetrain.getMaxLinearSpeedMetersPerSec();
                            double vy = -controller.getLeftX() * drivetrain.getMaxLinearSpeedMetersPerSec();
                            double omega = -controller.getRightX() * drivetrain.getMaxAngularSpeedRadPerSec();
                            drivetrain.runVelocity(new edu.wpi.first.math.kinematics.ChassisSpeeds(vx, vy, omega));
                        },
                        drivetrain));
        // binding for shooting
        controller.rightTrigger().whileTrue(shooter.setShooter(10, 10));

        // binding for dropping ground intake and running intake motor
        controller
                .leftBumper()
                .onTrue(intake.moveToPosition(Degrees.of(90)).alongWith(intake.spinManual(10)));

        // binding for stowing intake and stopping intake motor
        controller
                .rightBumper()
                .onTrue(intake.moveToPosition(Degrees.of(0)).alongWith(intake.spinManual(0)));

        // binding for unjamming
        controller
                .y()
                .whileTrue(intake.spinManual(-10));

        //binding for climber up
        controller
                .a()
                .onTrue(climber.moveToPosition(1));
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
        double elevatorPos = 0.0;
        mechanisms.publishComponentPoses(elevatorPos, elevatorPos);

        Logger.recordOutput("Robot/ElevatorPos", elevatorPos);
        Logger.recordOutput("Drive/Pose", drive.getPose());
        Logger.recordOutput("Robot/Mode", Constants.currentMode.toString());
        Logger.recordOutput("Robot/Disabled", DriverStation.isDisabled());
    }
}
