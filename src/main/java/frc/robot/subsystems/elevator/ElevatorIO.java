package frc.robot.subsystems.elevator;

import static edu.wpi.first.units.Units.Amps;

import badgerutils.advantagekit.talonfx.LoggedTalonFX;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Distance;
import org.littletonrobotics.junction.AutoLog;

public interface ElevatorIO {
  @AutoLog
  public static class ElevatorIOInputs {
    public LoggedTalonFX leftMotor;
    public LoggedTalonFX rightMotor;
  }

  public default void updateInputs(ElevatorIOInputs inputs) {}

  public default void setPosition(Distance height) {}

  public default Current getCurrent() {
    return Amps.of(0);
  }

  public default void zeroMotors() {}

  public default void setDutyCycle(double speed) {}
}
