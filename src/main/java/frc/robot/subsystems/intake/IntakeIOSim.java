package frc.robot.subsystems.intake;

import com.ctre.phoenix6.hardware.CANrange;
import com.ctre.phoenix6.hardware.TalonFX;

import static frc.robot.constants.Constants.motorCANBus;

public class IntakeIOSim implements IntakeIO{
    private TalonFX intakeMotor;
    private CANrange intakeCANrange;

    public IntakeIOSim() {
        intakeMotor = new TalonFX(IntakeConfigs.intakeMotorID, motorCANBus);
        intakeCANrange = new CANrange(IntakeConfigs.intakeCANrange, motorCANBus);
        PhysicsSim.getInstance().addTalonFX(intakeMotor);

    }
    public void updateInputs(IntakeIOInputs inputs) {
        inputs.velocityRPM = intakeMotor.getVelocity().getValueAsDouble();
        inputs.intakeSensorDetected = intakeCANrange.getIsDetected().getValue();
    }

    @Override
    public void setPower(double velocityRPM) {
        intakeMotor.set(velocityRPM);
    }

}
