package frc.robot.subsystems.pointer.commands;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.pointer.Pointer;

public class DrivePointer extends Command {
    // Each command should keep a reference to the subsystem(s) it is controlling.
    private final Pointer pointer;
    private final DoubleSupplier speedInput;

    public DrivePointer(Pointer pointer, DoubleSupplier speedInput) {
        this.pointer = pointer;
        this.speedInput = speedInput;
    }

    // This method is called once when the command is first scheduled. In this case,
    // it's not necessary to do anythign when initializing the DrivePointer command.
    @Override
    public void initialize() {

    }

    // This method is called roughly every 20 ms while the command is running. Most
    // logic which handles values that change over time should be here.
    @Override
    public void execute() {
        pointer.driveMotor(speedInput.getAsDouble());
    }

    // If this method returns true, the command will immediately stop running. This
    // can be used to stop a command prematurely. In general, this method should
    // just return false (or be excluded, since returning false in the default
    // behavior).
    @Override
    public boolean isFinished() {
        return false;
    }

    // This method is called once when the command ends. You should generally use
    // this method to preform any "cleanup" (stopping motors, resetting values,
    // etc.).
    @Override
    public void end(boolean interrupted) {
        pointer.stop();
    }
}
