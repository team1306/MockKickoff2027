package frc.robot.subsystems;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.Subsystem;
import frc.robot.subsystems.arm.Arm;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.intake.Intake;

public class Supersystem {
  // Subsystems
  private final Drive drive;
  private final Arm arm;
  private final Intake intake;
  private final Elevator elevator;

  public Supersystem(Drive drive, Arm arm, Elevator elevator, Intake intake) {
    this.drive = drive;
    this.arm = arm;
    this.intake = intake;
    this.elevator = elevator;
  }

  public void setState(SuperStates state) {
    Logger.recordOutput("Superstate", state.name());

    switch (state) {
      case CLIMBING:
        setClimbingState();
        break;
      case FLOOR_PICKUP:
        setFloorPickupState();
        break;
      case SWITCH_PLACING:
        setSwitchPlacingState();
        break;
      case SCALE_PlACING:
        setScalePlacingState();
        break;
      case HP_PLACING:
        setHPPlacingState();
        break;
      case NEUTRAL:
        setNeutralState();
        break;
      default:
        break;
    }
  }

  private void setClimbingState() {}

  private void setFloorPickupState() {}

  private void setSwitchPlacingState() {}

  private void setScalePlacingState() {}

  private void setHPPlacingState() {}

  private void setNeutralState() {
    cancelCommand(arm);
    cancelCommand(elevator);
    cancelCommand(intake);
  }

  public static void scheduleCommand(Command command) {
    for (Subsystem requriement : command.getRequirements()) {
        if (requriement.getCurrentCommand() != command) {
            CommandScheduler.getInstance().schedule(command);
            return;
        }
    }
  }

  public static void cancelCommand(Subsystem subsystem) {
    if (subsystem.getCurrentCommand() == subsystem.getDefaultCommand()) return;

    CommandScheduler.getInstance().cancel(subsystem.getCurrentCommand());
  }

  public enum SuperStates {
    CLIMBING,
    FLOOR_PICKUP,
    SWITCH_PLACING,
    SCALE_PlACING,
    HP_PLACING,
    NEUTRAL,
  }
}
