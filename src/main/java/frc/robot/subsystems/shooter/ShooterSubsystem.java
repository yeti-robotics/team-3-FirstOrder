package frc.robot.subsystems.shooter;

import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.ShooterIO;
import frc.robot.subsystems.ShooterIOInputsAutoLogged;
import org.littletonrobotics.junction.Logger;

public class ShooterSubsystem extends SubsystemBase {
    private ShooterIO io;
    private ShooterIOInputsAutoLogged inputs;

    public ShooterSubsystem(ShooterIO io) {
        this.io = io;
        this.inputs = new ShooterIOInputsAutoLogged();
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        Logger.processInputs("Shooter", inputs);

        // Explicitly record for Akita/NT4 visibility
        Logger.recordOutput("Shooter/RollerVoltage", inputs.rollerVoltage);

        // Also publish directly to NetworkTables so dashboards/akita can read it immediately
        NetworkTableInstance.getDefault()
                .getEntry("Shooter/RollerVoltage")
                .setDouble(inputs.rollerVoltage);
    }

    public Command setShooter(double feederVoltage, double shooterVoltage) {
        return runEnd(
                () -> {
                    io.setFeederVoltage(feederVoltage);
                    io.setShooterVoltage(shooterVoltage);
                },
                () -> {
                    io.setFeederVoltage(0);
                    io.setShooterVoltage(0);
                });
    }
}
