package frc.robot.subsystems.intake;

import static frc.robot.constants.Constants.RIO_BUS;

import com.ctre.phoenix6.hardware.CANrange;
import com.ctre.phoenix6.hardware.TalonFX;
import frc.robot.util.sim.PhysicsSim;

public class IntakeIOSim implements IntakeIO {
    private TalonFX intakeMotor;
    private CANrange intakeCANrange;

    public IntakeIOSim() {
        intakeMotor = new TalonFX(intakeMotor.getDeviceID(), RIO_BUS);
        intakeCANrange = new CANrange(intakeCANrange.getDeviceID(), RIO_BUS);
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
