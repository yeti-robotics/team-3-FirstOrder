package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.AutoLog;

public interface IntakeIO {
    @AutoLog
    public static class IntakeIOInputs {
        public double velocityRPM = 0.0;
        public boolean intakeSensorDetected = false;
    }

    public default void updateInputs(IntakeIOInputs inputs) {}

    public default void setPower(double velocityRPM) {}
}
