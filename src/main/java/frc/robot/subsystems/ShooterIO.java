package frc.robot.subsystems;
import org.littletonrobotics.junction.AutoLog;


public interface ShooterIO {
    public static class ShooterIOInputs {
        public double rollerVoltage = 0;
    }

    public default void updateInputs(ShooterIOInputs inputs) {}

    public default void setRollerVoltage(double volts) {}
}
