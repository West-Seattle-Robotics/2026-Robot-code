package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion;
import org.firstinspires.ftc.teamcode.collector.collector;
import org.firstinspires.ftc.teamcode.drivebase.MecanumDrive;
import org.firstinspires.ftc.teamcode.shooter.shooter;

@TeleOp(name="Mecanum Teleop", group="Iterative Opmode")

public class MecanumMain extends OpMode
{

    private MecanumDrive mecDrive;
    private collector collector;
    private shooter shooter;

    @Override
    public void init()
    {
        mecDrive = new MecanumDrive(hardwareMap);
        collector = new collector(hardwareMap);
        shooter = new shooter(hardwareMap);
    }

    @Override
    public void loop()
    {
        mecDrive.fieldDrive(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x);

        if (gamepad1.circle) {
            collector.intake();
        } else {
            collector.stop();
        }

        if (gamepad1.square) {
            collector.reverseIntake();
        } else {
            collector.stop();
        }

        if (gamepad1.right_trigger_pressed) {
            shooter.shoot();
        } else {
            shooter.shootStop();
        }

        if (gamepad1.leftBumperWasPressed()) {
            shooter.index();
        }
        else {
            shooter.indexStop();
        }

        if (gamepad1.leftTriggerWasPressed()) {
            shooter.indexReverse();
        }
        else {
            shooter.indexStop();
        }
    }
}
