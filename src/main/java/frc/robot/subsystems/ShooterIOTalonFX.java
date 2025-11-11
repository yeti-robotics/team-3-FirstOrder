package frc.robot.subsystems;

import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import frc.robot.constants.Constants;

public class ShooterIOTalonFX implements ShooterIO {
    private final TalonFX shooter;
//  private final CANRange shooterSensor;

    public ShooterIOTalonFX() {
        shooter = new TalonFX(ShooterConfigTalonFXReal.shooterID, Constants.motorCANBus);
    }


    public void setShooterVoltage(double volts) {
        shooter.setControl(new VoltageOut(volts));
    }
}
