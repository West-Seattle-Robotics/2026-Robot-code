package org.firstinspires.ftc.teamcode.collector;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class collector {
    //Overhead Motor
    private DcMotor overHeadMotor;

    //Constants
    private collectorConstants constants;

    /** Collector class that contains the collector motors & methods*/
    public collector (HardwareMap hardwareMap) {
        constants = new collectorConstants();

        overHeadMotor = hardwareMap.get(DcMotor.class, constants.overheadID);
        overHeadMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        overHeadMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    // Intake Method
    public void intake () {
        overHeadMotor.setPower(constants.overheadSpeed);
    }

    //reverse intake
    public void reverseIntake () {
        overHeadMotor.setPower(-constants.overheadSpeed);
    }

    public void goDown() {
        final double TICKS_PER_REV = 1425.1;// Replace with your motor's TPR
        double targetRadians = 2 * Math.PI;

        int targetTicks = (int) Math.round((targetRadians / (2 * Math.PI)) * TICKS_PER_REV);
        overHeadMotor.setTargetPosition(targetTicks);
    }

    public void goUp() {
        final double TICKS_PER_REV = 1425.1;
        // Replace with your motor's TPR
        double targetRadians = 2 * Math.PI;

        int targetTicks = (int) Math.round((targetRadians / (2 * Math.PI)) * TICKS_PER_REV);
        overHeadMotor.setTargetPosition(targetTicks);
    }

    // Expel Method
    public void expel () {
        overHeadMotor.setPower(-constants.overheadSpeed);
      }

    public void stop() {
        overHeadMotor.setPower(0);
      }
}
