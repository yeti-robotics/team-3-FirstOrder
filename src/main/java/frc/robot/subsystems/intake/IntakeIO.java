package frc.robot.subsystems.intake;

import edu.wpi.first.units.measure.Angle;
import org.littletonrobotics.junction.AutoLog;

public interface IntakeIO {
    @AutoLog
    class IntakeIOInputs {
        public double velocityRPM = 0.0;
    }

    default void updateInputs(IntakeIOInputs inputs) {}

    default void setPower(double velocityRPM) {}

    default void moveToPosition(Angle position) {}
}
