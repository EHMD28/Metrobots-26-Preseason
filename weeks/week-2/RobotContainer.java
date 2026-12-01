// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.pointer.Pointer;
import frc.robot.subsystems.pointer.commands.DrivePointer;
import frc.robot.subsystems.pointer.commands.StopPointer;
import frc.robot.subsystems.pointer.commands.TogglePointerLock;

public class RobotContainer {
    private final Pointer pointer;
    private final CommandXboxController gamepad;

    public RobotContainer() {
        this.pointer = new Pointer();
        this.gamepad = new CommandXboxController(0);

        configureBindings();
    }

    private void configureBindings() {
        pointer.setDefaultCommand(new DrivePointer(pointer, () -> gamepad.getLeftY()));
        gamepad.b().onTrue(new StopPointer(pointer));
        gamepad.leftTrigger().onTrue(new TogglePointerLock(pointer));
    }

    public Command getAutonomousCommand() {
        return Commands.print("No autonomous command configured");
    }
}
