package frc.robot;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.units.measure.Angle;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;
import com.reduxrobotics.canand.CanandEventLoop;
import com.reduxrobotics.sensors.canandgyro.Canandgyro;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import swervelib.SwerveDrive;
import swervelib.encoders.SwerveAbsoluteEncoder;

public class Robot extends TimedRobot {

  Canandgyro m_gyro = new Canandgyro(40);
  Drive drive = new Drive();


  CommandXboxController controller = new CommandXboxController(0);
  //CommandGenericHID controller = new CommandGenericHID(0);

  private Command autonomousCommand; 
  public Robot() {
    CanandEventLoop.getInstance();
    m_gyro.startCalibration();
    
   
    drive.setupPathPlanner();

    drive.setDefaultCommand(drive.drive(
        () -> MathUtil.applyDeadband(controller.getLeftY(), 0.1),
        () -> MathUtil.applyDeadband(controller.getLeftX(), 0.1),
        () -> MathUtil.applyDeadband(controller.getRightX(), 0.1)
      )
    );

    

   
    controller.y().onTrue(drive.resetPosition());
    
    
    // Drive tests: click these on the dashboard while enabled. Distance/speeds/PIDs are under "Tuning/".
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();
  }

  @Override
  public void autonomousInit() {
    autonomousCommand = AutoBuilder.buildAuto("W auto");
    if (autonomousCommand != null) { autonomousCommand.schedule(); }
  }

  @Override
  public void autonomousPeriodic() {}

  @Override
  public void teleopInit() {}

  @Override
  public void teleopPeriodic() {
    double heading = m_gyro.getYaw();
  
    double degrees = heading * 360.0;
    SmartDashboard.putNumber("Robot Heading", degrees);
  }

  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  @Override
  public void testInit() {}

  @Override
  public void testPeriodic() {}

  @Override
  public void simulationInit() {}

  @Override
  public void simulationPeriodic() {}
}
