package frc.robot.subsystems.climber;

import static frc.robot.constants.Constants.RIO_BUS;

import com.ctre.phoenix6.controls.PositionDutyCycle;
import com.ctre.phoenix6.hardware.TalonFX;

public class ClimberIOTalonFX implements ClimberIO {
    private final TalonFX climberMotor;

    public ClimberIOTalonFX() {
        climberMotor = new TalonFX(ClimberConfigIOTalonFXReal.climberMotorID, RIO_BUS);
    }

    @Override
    public void updateInputs(ClimberIO.ClimberIOInputs inputs) {
        // Provide a basic read of position to the inputs (if the TalonFX supports it in
        // sim/hardware)
        try {
            inputs.climberPosition = climberMotor.getPosition().getValueAsDouble();
        } catch (Throwable t) {
            // If reading fails (e.g., in sim), leave as default
        }
    }

    @Override
    public void moveToPosition(double position) {
        climberMotor.setControl(new PositionDutyCycle(position));
    }
}
