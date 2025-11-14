package frc.robot.subsystems.intake;

import static frc.robot.constants.Constants.RIO_BUS;

import com.ctre.phoenix6.controls.MotionMagicTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.CANrange;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.units.measure.Angle;
import frc.robot.util.sim.PhysicsSim;

public class IntakeIOSim implements IntakeIO {
    private TalonFX intakeMotor, flipMotor;
    private CANrange intakeCANrange;
    private final MotionMagicTorqueCurrentFOC magicRequest = new MotionMagicTorqueCurrentFOC(0);

    public IntakeIOSim() {
        intakeMotor = new TalonFX(intakeMotor.getDeviceID(), RIO_BUS);
        flipMotor = new TalonFX(flipMotor.getDeviceID(), RIO_BUS);
        PhysicsSim.getInstance().addTalonFX(intakeMotor);
        PhysicsSim.getInstance().addTalonFX(intakeMotor);
    }

    public void updateInputs(IntakeIOInputs inputs) {
        inputs.velocityRPM = intakeMotor.getVelocity().getValueAsDouble();
    }

    @Override
    public void setPower(double velocityRPM) {
        intakeMotor.set(velocityRPM);
    }

    public void moveToPosition(Angle position) {
        flipMotor.setControl(magicRequest.withPosition(position));
    }
}
