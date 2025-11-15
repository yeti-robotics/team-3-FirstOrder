// Copyright (c) FIRST and other WPILib contributors.

// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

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

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {

    CommandXboxController primary;

    // Subsystems
    private final Drive drive;
    private final ShooterSubsystem shooter;
    private final IntakeSubsystem intake;
    private final Mechanisms mechanisms;

    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {
        GyroIO gyroIO = null;
        ModuleIO flModuleIO = null;
        ModuleIO frModuleIO = null;
        ModuleIO blModuleIO = null;
        ModuleIO brModuleIO = null;
        IntakeIO intakeIO = null;
        ShooterIO shooterIO = null;

        if (Constants.currentMode == Constants.Mode.SIM) {
            gyroIO = new GyroIOPigeon2();
            flModuleIO = new ModuleIOSim(TunerConstants.FrontLeft);
            frModuleIO = new ModuleIOSim(TunerConstants.FrontRight);
            blModuleIO = new ModuleIOSim(TunerConstants.BackLeft);
            brModuleIO = new ModuleIOSim(TunerConstants.BackRight);
            intakeIO = new IntakeIOSim();
            shooterIO = new ShooterIOTalonFX();
        } else {
            gyroIO = new GyroIOPigeon2();
            flModuleIO = new ModuleIOTalonFX(TunerConstants.FrontLeft);
            frModuleIO = new ModuleIOTalonFX(TunerConstants.FrontRight);
            blModuleIO = new ModuleIOTalonFX(TunerConstants.BackLeft);
            brModuleIO = new ModuleIOTalonFX(TunerConstants.BackRight);
            intakeIO = new IntakeIOSim();
            shooterIO = new ShooterIOTalonFX();
        }

        drive = new Drive(gyroIO, flModuleIO, frModuleIO, blModuleIO, brModuleIO);
        shooter = new ShooterSubsystem(shooterIO);
        intake = new IntakeSubsystem(intakeIO);
        mechanisms = new Mechanisms();

        configureBindings();
    }

    /**
     * Use this method to define your trigger->command mappings. Triggers can be created via the
     * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
     * predicate, or via the named factories in {@link
     * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
     * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
     * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
     * joysticks}.
     */
    private void configureBindings() {}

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
