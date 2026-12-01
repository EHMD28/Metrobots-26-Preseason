package frc.robot.subsystems.pointer.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.pointer.Pointer;

public class TogglePointerLock extends Command {
    private final Pointer pointer;

    public TogglePointerLock(Pointer pointer) {
        this.pointer = pointer;
    }

    @Override
    public void initialize() {
        pointer.setLocked(!pointer.isLocked());
    }
}
