package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class LimelightSubsystem {

    Telemetry telemetry;
    Limelight3A limelight;

    public LimelightSubsystem(Telemetry telemetry, HardwareMap hardwareMap) {
        this.telemetry = telemetry;

        limelight = hardwareMap.get(Limelight3A.class, "limelight");
    }

    public void populateTelemetry() {
        telemetry.addData("Limelight TX", getTX());
    }

    public double getTX() {
        LLResult result = limelight.getLatestResult();
        return  result.getTx();
    }

    public void startLimelight(boolean blueAlliance) {
        if (blueAlliance) {
            limelight.pipelineSwitch(0);
            limelight.start();
        } else {
            limelight.pipelineSwitch(1);
            limelight.start();
        }
    }


}
