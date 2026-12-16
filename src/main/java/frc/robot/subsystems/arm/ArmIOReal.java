package frc.robot.subsystems.arm;

import badgerutils.advantagekit.talonfx.TalonFXSignals;
import com.ctre.phoenix6.controls.MotionMagicTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.units.measure.Angle;

public class ArmIOReal implements ArmIO {
  private TalonFX hingeMotor = new TalonFX(1);
  private TalonFXSignals hingeMotorSignals = new TalonFXSignals(hingeMotor);
  private final MotionMagicTorqueCurrentFOC positionRequest = new MotionMagicTorqueCurrentFOC(0);

  @Override
  public void setAngle(Angle a) {
    positionRequest.withPosition(a);
    hingeMotor.setControl(positionRequest);
  }

  @Override
  public void reset() {}

  @Override
  public void blowUp() {
    System.out.println("***ARM PANIC***");
    System.exit(0);
  }

  @Override
  public void updateInputs(ArmIOInputs inputs) {
    inputs.hingeMotor = hingeMotorSignals.createLoggedTalonFX();
  }
}
