package frc.robot.subsystems.climber;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.AutoLogOutputManager;
import org.littletonrobotics.junction.Logger;

public class ClimberSubsystem extends SubsystemBase {
    private ClimberIO io;
    ClimberIOInputsAutoLogged inputs;

    public ClimberSubsystem(ClimberIO io) {
        this.io = io;
        this.inputs = new ClimberIOInputsAutoLogged();
        AutoLogOutputManager.addObject(this);
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        Logger.processInputs("Climber", inputs);
    }

    public Command moveToPosition(double position) {
        return run(
                () -> {
                    io.moveToPosition(position);
                });
    }
}
