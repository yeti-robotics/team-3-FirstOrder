package frc.robot.util.sim;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.smartdashboard.Mechanism2d;
import edu.wpi.first.wpilibj.smartdashboard.MechanismLigament2d;
import edu.wpi.first.wpilibj.util.Color;
import edu.wpi.first.wpilibj.util.Color8Bit;
import org.littletonrobotics.junction.AutoLogOutput;
import org.littletonrobotics.junction.AutoLogOutputManager;
import org.littletonrobotics.junction.Logger;

public class Mechanisms {
    public Mechanism2d elevatorMech;
    private final MechanismLigament2d liftLigament;

    @AutoLogOutput(key = "ComponentPoses/Real")
    private Pose3d[] realComponentPoses;

    @AutoLogOutput(key = "ComponentPoses/Target")
    private Pose3d[] targetComponentPoses;

    public void publishComponentPoses(double realElevatorPos, double targetElevatorPos) {
        realComponentPoses = makeComponentPoses(realElevatorPos);
        targetComponentPoses = makeComponentPoses(targetElevatorPos);

        // Also explicitly record to Epilogue/NT4 to ensure Akita/NT users can see them
        Logger.recordOutput("ComponentPoses/Real", realComponentPoses);
        Logger.recordOutput("ComponentPoses/Target", targetComponentPoses);
    }

    public Mechanisms() {
        elevatorMech = new Mechanism2d(Units.inchesToMeters(60), Units.inchesToMeters(100));

        liftLigament =
                elevatorMech
                        .getRoot("startPoint", Units.inchesToMeters(30), Units.inchesToMeters(4))
                        .append(
                                new MechanismLigament2d(
                                        "lift",
                                        Units.feetToMeters(3),
                                        90,
                                        6,
                                        new Color8Bit(Color.kRed)));
        elevatorMech
                .getRoot("startPoint", Units.inchesToMeters(30), Units.inchesToMeters(4))
                .append(
                        new MechanismLigament2d(
                                "bottom",
                                Units.feetToMeters(3),
                                0,
                                6,
                                new Color8Bit(Color.kGreen)));

        Logger.recordOutput("Mechanisms/CoralManipulator", elevatorMech.toString());
        AutoLogOutputManager.addObject(this);
    }

    public void updateElevatorMech(double elevatorPos) {
        liftLigament.setLength(Units.inchesToMeters((elevatorPos * 6) + 1));
        Logger.recordOutput("Mechanisms/CoralManipulator", elevatorMech.toString());
    }

    public Pose3d[] makeComponentPoses(double elevatorPos) {
        double elevatorStageHeight = Units.inchesToMeters(elevatorPos * 8.6);
        double carriageHeight = Units.inchesToMeters(elevatorPos * 15);
        return new Pose3d[] {
            new Pose3d(
                    Units.inchesToMeters(-8),
                    0.0,
                    Units.inchesToMeters(2.625) + elevatorStageHeight,
                    Rotation3d.kZero),
            new Pose3d(
                    Units.inchesToMeters(-4.13),
                    0,
                    Units.inchesToMeters(10.22) + carriageHeight,
                    Rotation3d.kZero)
        };
    }
}
