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

  public Command setPositionCommand(Distance levelenum) {
    return Commands.startEnd(() -> setPosition(levelenum), () -> {}, this);
  }

  public Command setDutyCycleCommand(double speed) {
    return Commands.startEnd(() -> io.setDutyCycle(speed), () -> {}, this);
  }

  public Command waitUntilCurrentZero() {
    return Commands.waitUntil(
        () -> {
          return io.getCurrent().in(Amps) > 2;
        });
  }

  public Command mySequentialCommand() {
    Command deadlineCommand = Commands.waitSeconds(1);

    Command command1 = setPositionCommand(ElevatorPositions.LEVEL_1.height).withTimeout(1);
    Command command2 = setPositionCommand(ElevatorPositions.LEVEL_2.height).withTimeout(1);
    Command command3 =
        setPositionCommand(ElevatorPositions.LEVEL_3.height).withDeadline(deadlineCommand);
    Command command4 = command1.andThen(command2).andThen(command3);
    return command4;
  }

  public Command GoToBottom() {
    Command goDownCommand =
        Commands.race(setDutyCycleCommand(-0.1), waitUntilCurrentZero())
            .andThen(Commands.runOnce(() -> io.zeroMotors()));
    return goDownCommand;
  }

  // public Command runElevatorCommand()
}
