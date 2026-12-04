package frc.robot.subsystems.drive.climber;
import org.littletonrobotics.junction.AutoLog;

import badgerutils.advantagekit.talonfx.LoggedTalonFX;

public interface ClimberIO {
    @AutoLog
    public static class ClimberIOInputs {
        public LoggedTalonFX climberMotor;
    }
    public default void updateInputs(ClimberIOInputs inputs) {}

    public default void setDutyCycle(double dutyCycle) {}
}
