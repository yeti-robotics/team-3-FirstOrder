package frc.robot.subsystems.shooter;

import static frc.robot.constants.Constants.RIO_BUS;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.CANrange;
import com.ctre.phoenix6.hardware.TalonFX;
import frc.robot.subsystems.ShooterIO;

public class ShooterIOTalonFX implements ShooterIO {
    private final TalonFX primaryShooterMotor;
    private final TalonFX secondaryShooterMotor;
    private final TalonFX feederMotor;
    private final CANrange canRangeShooter;

    public ShooterIOTalonFX() {
        primaryShooterMotor = new TalonFX(ShooterConfigTalonFXReal.primaryShooterMotorID, RIO_BUS);
        secondaryShooterMotor =
                new TalonFX(ShooterConfigTalonFXReal.secondaryShooterMotorID, RIO_BUS);
        feederMotor = new TalonFX(ShooterConfigTalonFXReal.feederMotorID, RIO_BUS);
        canRangeShooter = new CANrange(ShooterConfigTalonFXReal.canRangeShooterID, RIO_BUS);

        secondaryShooterMotor.setControl(
                new Follower(ShooterConfigTalonFXReal.primaryShooterMotorID, false));
    }

    public void setShooterVoltage(double feederVolts, double shooterVolts) {
        feederMotor.setControl(new VoltageOut(feederVolts));
        primaryShooterMotor.setControl(new VoltageOut(shooterVolts));
    }
}
