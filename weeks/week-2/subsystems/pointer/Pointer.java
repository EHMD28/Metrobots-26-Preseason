package frc.robot.subsystems.pointer;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Pointer extends SubsystemBase {
    private double currentSpeed = 0.0;
    private boolean isLocked = false;
    private final SparkMax spark;

    public Pointer() {
        spark = new SparkMax(PointerConstants.pointerCanId, MotorType.kBrushless);
    }

    public void setCurrentSpeed(double currentSpeed) {
        this.currentSpeed = currentSpeed;
    }

    public void setLocked(boolean isLocked) {
        this.isLocked = isLocked;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void driveMotor(double speed) {
        if (!isLocked) {
            this.currentSpeed = speed;
        }
        spark.set(currentSpeed);
    }

    public void stop() {
        spark.stopMotor();
    }
}
