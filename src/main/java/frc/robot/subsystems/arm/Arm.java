package frc.robot.subsystems.arm;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Arm extends SubsystemBase {
  private final ArmIOInputsAutoLogged inputs = new ArmIOInputsAutoLogged();
  private final ArmIO io;

  public Arm(ArmIO io) {
    this.io = io;
  }
  @Override
  public void periodic(){
      io.updateInputs(inputs);
      Logger.processInputs("Arm", inputs);
  }
  public void setAngle(Angle a){
      io.setAngle(a);
      Logger.recordOutput("Arm Requested Position", a);
  }
  public Command setPositionCommand(Angle a){
    return  Commands.startEnd(() -> setAngle(a), () -> {},this);
  }
}
