package frc.robot.subsystems.climber;

import static frc.robot.constants.Constants.RIO_BUS;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.PositionDutyCycle;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import frc.robot.subsystems.climber.ClimberIO;

public class ClimberIOTalonFX {
    private final TalonFX climberMotorRight;
    private final TalonFX climberMotorLeft;

    public ClimberIOTalonFX() {
        climberMotorRight = new TalonFX(ClimberConfigIOTalonFXReal.climberMotorRightID, RIO_BUS);
        climberMotorLeft = new TalonFX(ClimberConfigIOTalonFXReal.climberMotorLeftID, RIO_BUS);
    }

    public void setClimberPositionUp(double position) {
        climberMotorRight.setControl(new PositionDutyCycle(position));
        climberMotorLeft.setControl(new PositionDutyCycle(position));
    }

    public void setClimberPositionDown() {
        climberMotorRight.setControl(new PositionDutyCycle(0));
        climberMotorLeft.setControl(new PositionDutyCycle(0));
    }
}
