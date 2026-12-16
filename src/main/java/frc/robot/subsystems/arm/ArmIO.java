package frc.robot.subsystems.arm;

import badgerutils.advantagekit.talonfx.LoggedTalonFX;
import edu.wpi.first.units.measure.Angle;
import org.littletonrobotics.junction.AutoLog;

public interface ArmIO {
  @AutoLog
  public static class ArmIOInputs {
    public LoggedTalonFX hingeMotor;
  }

  public void setAngle(Angle a);

  public void reset();

  public void blowUp();

  public void updateInputs(ArmIOInputs inputs);
}
