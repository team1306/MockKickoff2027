package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.Subsystem;
import frc.robot.subsystems.arm.Arm;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.intake.Intake;

public class Supersystem {
  // Subsystems
  private final Drive drive;
  private final Arm arm;
  private final Intake intake;

  public Supersystem(Drive drive, Arm arm, Intake intake) {
    this.drive = drive;
    this.arm = arm;
    this.intake = intake;
  }

  public void setState() {}

  private void setClimbingState() {}

  private void setFloorPickupState() {}

  private void setSwitchPlacingState() {}

  private void setHPPlacingState() {}

  private void setNeutralState() {}

  public static void scheduleCommand(Command command) {}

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
