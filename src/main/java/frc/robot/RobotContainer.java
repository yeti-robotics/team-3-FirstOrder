// Copyright (c) FIRST and other WPILib contributors.

// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.Degrees;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.constants.Constants;
import frc.robot.subsystems.climber.ClimberIOInputsAutoLogged;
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

    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {
        shooter = new ShooterSubsystem(new ShooterIOTalonFX());
        intake = new IntakeSubsystem(new IntakeIOSim());
        climber = new ClimberSubsystem(new ClimberIOTalonFX());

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
}
