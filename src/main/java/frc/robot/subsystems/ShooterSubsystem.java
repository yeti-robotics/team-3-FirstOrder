package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ShooterSubsystem extends SubsystemBase {
    private ShooterIO io;
    private ShooterIOInputsAutoLogged inputs;

    private ShooterSubsystem(ShooterIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        Logger.processInouts("Shooter", inputs);
    }

    public ShooterSubsystem(ShooterIO io) {
        this.io = io;
    }

    public Command setShooter(double voltage) {
        return runEnd(
                () -> {
                    io.setRollerVoltage(voltage);
                },
                () -> {
                    io.setRollerVoltage(0);
                });
    }
}
