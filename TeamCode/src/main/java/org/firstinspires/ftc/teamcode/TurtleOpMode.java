package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystems.DeliverySubsystem;
import org.firstinspires.ftc.teamcode.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.LimelightSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.ShooterSubsystem;
//import org.firstinspires.ftc.teamcode.subsystems.FlowerSubsystem;



public class TurtleOpMode extends OpMode {

    DriveSubsystem drive;
    ElapsedTime timer = new ElapsedTime();
    IntakeSubsystem intake;
    DeliverySubsystem delivery;
    ShooterSubsystem shooter;
 //   FlowerSubsystem flower;
    LimelightSubsystem limelight;


    @Override
    public void init() {
        drive = new DriveSubsystem(telemetry, hardwareMap);
        intake = new IntakeSubsystem(hardwareMap);
        delivery = new DeliverySubsystem(hardwareMap);
        shooter = new ShooterSubsystem(telemetry, hardwareMap);
        //flower = new FlowerSubsystem(hardwareMap);
        limelight = new LimelightSubsystem(telemetry, hardwareMap);
    }

    @Override
    public void loop() {
        drive.populateTelemetry();
        shooter.populateTelemetry();
        limelight.populateTelemetry();
    }

}
