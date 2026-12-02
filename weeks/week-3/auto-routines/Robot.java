// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import frc.robot.autos.AlternativeAuto;
import frc.robot.autos.DefaultAuto;

public class Robot extends TimedRobot {
    private final RobotContainer robotContainer;
    private Command selectedAuto;
    private final SendableChooser<Command> chooser = new SendableChooser<>();

    public Robot() {
        robotContainer = new RobotContainer();
        chooser.setDefaultOption("Default", new DefaultAuto());
        chooser.setDefaultOption("Alternative", new AlternativeAuto());
        SmartDashboard.putData(chooser); // This is so the driver can select a specific auto from the user interface.
    }

    @Override
    public void robotPeriodic() {
        CommandScheduler.getInstance().run();
    }

    @Override
    public void disabledInit() {
    }

    @Override
    public void disabledPeriodic() {
    }

    @Override
    public void disabledExit() {
    }

    @Override
    public void autonomousInit() {
        this.selectedAuto = chooser.getSelected();

        if (this.selectedAuto != null) {
            CommandScheduler.getInstance().schedule(this.selectedAuto);
        }
    }

    @Override
    public void autonomousPeriodic() {
    }

    @Override
    public void autonomousExit() {
    }

    @Override
    public void teleopInit() {
        if (selectedAuto != null) {
            selectedAuto.cancel();
        }
    }

    @Override
    public void teleopPeriodic() {
    }

    @Override
    public void teleopExit() {
    }

    @Override
    public void testInit() {
        CommandScheduler.getInstance().cancelAll();
    }

    @Override
    public void testPeriodic() {
    }

    @Override
    public void testExit() {
    }
}
