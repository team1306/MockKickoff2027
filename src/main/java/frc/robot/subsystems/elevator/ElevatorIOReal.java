package frc.robot.subsystems.elevator;

import static edu.wpi.first.units.Units.Inches;

import badgerutils.advantagekit.PIDTunable;
import badgerutils.advantagekit.talonfx.TalonFXSignals;
import badgerutils.motor.MotorGroup;
import com.ctre.phoenix6.configs.SlotConfigs;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.MotionMagicTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Distance;
import frc.robot.Constants;

public class ElevatorIOReal implements ElevatorIO {
  private final TalonFX leftMotor = new TalonFX(Constants.CanIds.ELEVATOR_MOTOR_LEFT_ID);
  private final TalonFX rightMotor = new TalonFX(Constants.CanIds.ELEVATOR_MOTOR_RIGHT_ID);

  private final TalonFXSignals leftMotorSignals = new TalonFXSignals(leftMotor);
  private final TalonFXSignals rightMotorSignals = new TalonFXSignals(rightMotor);

  private final PIDTunable pidTunable =
      new PIDTunable(
          "Arm", SlotConfigs.from(ElevatorConstants.MOTOR_CONFIG_CW.Slot0), leftMotor, rightMotor);

  private final MotorGroup motorGroup = new MotorGroup(leftMotor, rightMotor);

  private final MotionMagicTorqueCurrentFOC positionRequest = new MotionMagicTorqueCurrentFOC(0);

  public ElevatorIOReal() {
    leftMotor.getConfigurator().apply(ElevatorConstants.MOTOR_CONFIG_CW);
    rightMotor.getConfigurator().apply(ElevatorConstants.MOTOR_CONFIG_CCW);
  }

  @Override
  public void updateInputs(ElevatorIOInputs inputs) {
    inputs.leftMotor = leftMotorSignals.createLoggedTalonFX();
    inputs.rightMotor = rightMotorSignals.createLoggedTalonFX();
  }

  @Override
  public void setPosition(Distance height) {

    positionRequest.withPosition(
        height.in(Inches) * ElevatorConstants.INCHES_TO_ROTATIONS); // updates request
    motorGroup.setControl(positionRequest); // applies request
  }

  @Override
  public Current getCurrent() {
    return leftMotorSignals.getStatorCurrent();
  }

  @Override
  public void zeroMotors() {
    leftMotor.setPosition(0);
    rightMotor.setPosition(0);
  }

  @Override
  public void setDutyCycle(double speed) {
    leftMotor.setControl(new DutyCycleOut(speed));
    rightMotor.setControl(new DutyCycleOut(speed));
  }
}
