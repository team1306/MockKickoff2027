package frc.robot.subsystems.arm;

import badgerutils.advantagekit.PIDTunable;
import badgerutils.advantagekit.cancoder.CANCoderSignals;
import badgerutils.advantagekit.talonfx.TalonFXSignals;
import com.ctre.phoenix6.configs.SlotConfigs;
import com.ctre.phoenix6.controls.MotionMagicTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.units.measure.Angle;
import frc.robot.Constants;

public class ArmIOReal implements ArmIO {
  private TalonFX hingeMotor = new TalonFX(Constants.CanIds.ARM_MOTOR_ID);
  private TalonFXSignals hingeMotorSignals = new TalonFXSignals(hingeMotor);
  private final CANcoder encoder = new CANcoder(Constants.CanIds.ARM_ENCODER_ID);
  private final CANCoderSignals encoderSignals = new CANCoderSignals(encoder);
  private final PIDTunable pidTunable =
      new PIDTunable("Arm", SlotConfigs.from(ArmConstants.MOTOR_CONFIG_CW.Slot0), hingeMotor);
  private final MotionMagicTorqueCurrentFOC positionRequest = new MotionMagicTorqueCurrentFOC(0);

  public ArmIOReal() {
    hingeMotor.getConfigurator().apply(ArmConstants.MOTOR_CONFIG_CW);
  }

  @Override
  public void setAngle(Angle a) {
    positionRequest.withPosition(a);
    hingeMotor.setControl(positionRequest);
  }

  @Override
  public void updateInputs(ArmIOInputs inputs) {
    inputs.hingeMotor = hingeMotorSignals.createLoggedTalonFX();
    inputs.encoder = encoderSignals.createLoggedCANCoder();
  }
}
