package frc.robot.subsystems.Pointer;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Pointer extends SubsystemBase {
    PIDController controller = new PIDController(
            PointerConstants.kP,
            PointerConstants.kI,
            PointerConstants.kD);
    SparkMax spark = new SparkMax(0, MotorType.kBrushless);
    RelativeEncoder encoder = spark.getEncoder();
    private static final double targetRpm = 2000.0; // rpm

    @Override
    public void periodic() {
        double currentRpm = encoder.getVelocity();
        double controlSignal = controller.calculate(currentRpm, targetRpm);
        spark.set(controlSignal / PointerConstants.MAX_RPM);
    }
}
