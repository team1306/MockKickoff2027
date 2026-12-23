package frc.robot.subsystems.intake;

import badgerutils.advantagekit.talonfx.LoggedTalonFX;
import org.littletonrobotics.junction.AutoLog;

public interface IntakeIO {
  @AutoLog
  public static class IntakeIOInputs {
    public LoggedTalonFX motor1;
    public LoggedTalonFX motor2;
  }

  public default void setDutyCycle(double dutyCycle) {}

  public default void updateInputs(IntakeIOInputs inputs) {}
}
