package frc.robot.subsystems.elevator;

import static edu.wpi.first.units.Units.Amps;

import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Elevator extends SubsystemBase {
  private final ElevatorIOInputsAutoLogged inputs = new ElevatorIOInputsAutoLogged();
  private final ElevatorIO io;

  // elevator constructor
  public Elevator(ElevatorIO io) {
    this.io = io;
  }

  /*
   * this function is periodically called to update the inputs to the elevator
   */
  @Override
  public void periodic() {
    io.updateInputs(inputs);
    Logger.processInputs("Elevator", inputs);
  }

  public void setPosition(Distance height) {
    io.setPosition(height);
    Logger.recordOutput("Elevator/Requested Position", height);
  }

  public Command setPositionCommand(Distance height) {
    return Commands.startEnd(() -> setPosition(height), () -> {}, this);
  }

  public Command setDutyCycleCommand(double speed) {
    return Commands.startEnd(() -> io.setDutyCycle(speed), () -> {}, this);
  }

  public Command waitUntilCurrentZeroCommand() {
    return Commands.waitUntil(
        () -> {
          return io.getCurrent().in(Amps) > 2;
        });
  }


  public Command homeMotorsCommand() {
    Command goDownCommand =
        Commands.race(setDutyCycleCommand(-0.1), waitUntilCurrentZeroCommand())
            .andThen(Commands.runOnce(() -> io.zeroMotors()));
    return goDownCommand;
  }

  // public Command runElevatorCommand()
}
