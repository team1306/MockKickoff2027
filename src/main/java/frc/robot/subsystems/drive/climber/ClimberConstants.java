package frc.robot.subsystems.drive.climber;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import badgerutils.motor.MotorConfigUtils;

public class ClimberConstants {
    public static final TalonFXConfiguration CW_CLIMBER_MOTOR_CONFIGS_CONFIGURATION = new TalonFXConfiguration()
        .withMotorOutput(MotorConfigUtils.createMotorOutputConfig(
            InvertedValue.Clockwise_Positive,
             NeutralModeValue.Coast))
        .withCurrentLimits(MotorConfigUtils.createCurrentLimitsConfig(
            Amps.of(60), 
            Amps.of(80)));
    public static final TalonFXConfiguration CCW_CLIMBER_MOTOR_CONFIGS_CONFIGURATION = MotorConfigUtils.createInvertedConfig(CW_CLIMBER_MOTOR_CONFIGS_CONFIGURATION);    
}
