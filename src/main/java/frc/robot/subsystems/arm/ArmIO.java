package frc.robot.subsystems.arm;

import badgerutils.advantagekit.cancoder.LoggedCANCoder;
import badgerutils.advantagekit.talonfx.LoggedTalonFX;
import edu.wpi.first.units.measure.Angle;
import org.littletonrobotics.junction.AutoLog;

public interface ArmIO {
  @AutoLog
  public static class ArmIOInputs {
    public LoggedTalonFX hingeMotor;
    public LoggedCANCoder encoder;
  }

  public default void setAngle(Angle a) {}

  public default void updateInputs(ArmIOInputs inputs) {}
  ;
}
