package frc.robot.subsystems.intake;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class IntakeSubsystem extends SubsystemBase {
    private IntakeIO io;
    private IntakeIOInputsAutoLogged inputs;

    private IntakeSubsystem(IntakeIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        Logger.processInputs("Intake", inputs);
    }

    public boolean intakeSensorDetected() {
        return inputs.intakeSensorDetected;
    }

    public double getVelocityRPM() {
        return inputs.velocityRPM;
    }

    public void stopMotor() {
        io.setPower(0);
    }

    public Command lemonIsSafe() {
        return runEnd(() -> io.setPower(0.25), () -> stopMotor()).until(this::intakeSensorDetected);
    }

    public Command spinManual(double velocityRPM) {
        return runEnd(() -> io.setPower(velocityRPM), () -> stopMotor());
    }
}
