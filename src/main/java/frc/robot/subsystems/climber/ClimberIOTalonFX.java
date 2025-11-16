package frc.robot.subsystems.climber;

import static frc.robot.constants.Constants.RIO_BUS;

import com.ctre.phoenix6.controls.PositionDutyCycle;
import com.ctre.phoenix6.hardware.TalonFX;

public class ClimberIOTalonFX implements ClimberIO {
    private final TalonFX climberMotorRight;
    private final TalonFX climberMotorLeft;

    public ClimberIOTalonFX() {
        climberMotorRight = new TalonFX(ClimberConfigIOTalonFXReal.climberMotorRightID, RIO_BUS);
        climberMotorLeft = new TalonFX(ClimberConfigIOTalonFXReal.climberMotorLeftID, RIO_BUS);
    }

    @Override
    public void updateInputs(ClimberIO.ClimberIOInputs inputs) {
        // Provide a basic read of position to the inputs (if the TalonFX supports it in
        // sim/hardware)
        try {
            inputs.climberPosition = climberMotorRight.getPosition().getValueAsDouble();
        } catch (Throwable t) {
            // If reading fails (e.g., in sim), leave as default
        }
    }

    @Override
    public void moveToPosition(double position) {
        climberMotorRight.setControl(new PositionDutyCycle(position));
        climberMotorLeft.setControl(new PositionDutyCycle(position));
    }
}
