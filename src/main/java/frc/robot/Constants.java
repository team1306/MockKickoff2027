package frc.robot;

import static edu.wpi.first.units.Units.Amps;

import edu.wpi.first.units.measure.Current;
import edu.wpi.first.wpilibj.RobotBase;

/**
 * This class defines the runtime mode used by AdvantageKit. The mode is always "real" when running
 * on a roboRIO. Change the value of "simMode" to switch between "sim" (physics sim) and "replay"
 * (log replay from a file).
 */
public final class Constants {
  public static final Mode simMode = Mode.SIM;
  public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;

  public static class Locations {}

  public static class Tolerances {}

  public static class CurrentLimits {
    public static final Current DRIVE_STATOR = Amps.of(70);
    public static final Current DRIVE_SUPPLY = Amps.of(60);
    public static final Current STEER_STATOR = Amps.of(60);
  }

  public static class CanIds {
    public static final int ARM_MOTOR_ID = 37;
    public static final int ARM_ENCODER_ID = 38;
    public static final int ELEVATOR_MOTOR_LEFT_ID = 39;
    public static final int ELEVATOR_MOTOR_RIGHT_ID = 40;
  }

  public static enum Mode {
    /** Running on a real robot. */
    REAL,

    /** Running a physics simulator. */
    SIM,

    /** Replaying from a log file. */
    REPLAY
  }
}
