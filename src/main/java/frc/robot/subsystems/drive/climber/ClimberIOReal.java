package frc.robot.subsystems.drive.climber;

import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.hardware.TalonFX;

import badgerutils.advantagekit.talonfx.TalonFXSignals;
import badgerutils.motor.MotorGroup;
import frc.robot.Constants;


public class ClimberIOReal implements ClimberIO {
    private final TalonFX climbMotor;
    private final TalonFXSignals climbMotorSignals;
    private final MotorGroup motorGroup;

    private final DutyCycleOut dutyCycleRequest;
    public ClimberIOReal() {
        climbMotor = TalonFX(Constants.CanIds.CLIMBER_MOTOR);

        climbMotor.getConfigurator().apply(ClimberConstants.CW_CLIMBER_MOTOR_CONFIGS_CONFIGURATION);
        climbMotorSignals = new TalonFXSignals(climbMotor);

        motorGroup = new MotorGroup(climbMotor);

        dutyCycleRequest = new DutyCycleOut(0.0).withEnableFOC(true);
    }
    @Override
    private void updateInputs(ClimberIOInputs inputs) {
        inputs.climberMotor = climbMotorSignals.createLoggedTalonFX();

    }
    @Override
    public void setDutyCycle(double dutyCycle) {
        dutyCycleRequest.Output = dutyCycle;
        motorGroup.setControl(dutyCycleRequest);
    }
    

}
