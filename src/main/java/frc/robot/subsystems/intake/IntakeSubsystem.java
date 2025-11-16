package frc.robot.subsystems.intake;

import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.AutoLogOutput;
import org.littletonrobotics.junction.AutoLogOutputManager;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.inputs.LoggableInputs;

public class IntakeSubsystem extends SubsystemBase {
    private IntakeIO io;
    private IntakeIOInputsAutoLogged inputs;

    public IntakeSubsystem(IntakeIO io) {
        this.io = io;
        this.inputs = new IntakeIOInputsAutoLogged();
        AutoLogOutputManager.addObject(this);
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        Logger.processInputs("Intake", (LoggableInputs) inputs);

        Logger.recordOutput("Intake/VelocityRPM", inputs.velocityRPM);

        NetworkTableInstance.getDefault()
                .getEntry("Intake/VelocityRPM")
                .setDouble(inputs.velocityRPM);
    }

    @AutoLogOutput(key = "Intake/VelocityRPM")
    private double getVelocityRPMLogged() {
        return inputs.velocityRPM;
    }

    public Command moveToPosition(Angle position) {
        return runOnce(() -> io.moveToPosition(position));
    }

    public double getVelocityRPM() {
        return inputs.velocityRPM;
    }

    public void stopMotor() {
        io.setPower(0);
    }

    public Command spinManual(double velocityRPM) {
        return runEnd(() -> io.setPower(velocityRPM), () -> stopMotor());
    }

    public Command moveToPositionAndSpin(Angle position, double velocityRPM) {
        Command setPos = runOnce(() -> io.moveToPosition(position));
        Command spin = runEnd(() -> io.setPower(velocityRPM), () -> stopMotor());
        return setPos.andThen(spin);
    }
}
