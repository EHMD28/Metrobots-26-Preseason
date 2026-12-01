package frc.robot.subsystems.pointer.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.pointer.Pointer;

public class StopPointer extends Command {
    private final Pointer pointer;

    public StopPointer(Pointer pointer) {
        this.pointer = new Pointer();
    }

    @Override
    public void initialize() {
        pointer.stop();
    }
}
