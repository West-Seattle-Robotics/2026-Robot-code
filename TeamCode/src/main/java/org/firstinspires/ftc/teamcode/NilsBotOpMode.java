package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.PIDCoefficients;

import org.firstinspires.ftc.teamcode.drive.NilsBotConstants;
import org.firstinspires.ftc.teamcode.drive.NilsBotDrive;
import org.firstinspires.ftc.teamcode.drive.NilsBotFancyDrive;

@TeleOp(name="My First OpMode", group="Iterative Opmode")
public class NilsBotOpMode extends OpMode {

    //bot... drives.... drive things... send tweet
    public NilsBotFancyDrive driveBase;

    //thing that does a thing (initiation stuff)
    @Override
    public void init() {

        driveBase = new NilsBotFancyDrive(hardwareMap);
    }

    //
    @Override
    public void loop() {

        driveBase.drive(gamepad1.left_stick_x, gamepad1.left_stick_y);
        driveBase.rotate((double)gamepad1.right_stick_x);
    }
}
