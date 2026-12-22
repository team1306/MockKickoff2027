package frc.robot.subsystems.arm;

import static edu.wpi.first.units.Units.Degree;

import edu.wpi.first.units.measure.Angle;

public enum ArmPositions {
  POS_0(Degree.of(0)),
  POS_30(Degree.of(30)),
  POS_45(Degree.of(45)),
  POS_60(Degree.of(60)),
  POS_90(Degree.of(90)),
  POS_120(Degree.of(120)),
  POS_135(Degree.of(135)),
  POS_150(Degree.of(150)),
  POS_180(Degree.of(180)),
  POS_210(Degree.of(210)),
  POS_240(Degree.of(240)),
  POS_270(Degree.of(270)),
  POS_MIN(Degree.of(0)),
  POS_MAX(Degree.of(270)); // I DON'T ACTUALLY KNOW WHAT THE MAX SHOULD BE

  public final Angle angle;

  private ArmPositions(Angle a) {
    this.angle = a;
  }
}
