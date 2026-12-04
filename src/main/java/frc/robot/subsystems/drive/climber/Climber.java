package frc.robot.subsystems.drive.climber;

import org.littletonrobotics.junction.Logger;

public class Climber extends SubsystemBase{
    public final ClimberIOInputsAutoLogged inputs = new ClimberIOInputsAutoLogged();
    public final ClimberIO climberIO;

    public Climber(ClimberIO climberIO) {
        this.climberIO = climberIO;
    }
    @Override
    public void periodic() {
        climberIO.updateInputs(inputs);
        Logger.processInputs("Climber", inputs);
    }
    public void setDutyCycle(double dutyCycle) {
        climberIO.setDutyCycle(dutyCycle);
        Logger.recordOutput("Climber/Requested Duty Cycle", dutyCycle);
    }
}
