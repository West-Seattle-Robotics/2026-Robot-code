package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.shooter.shooter;

@Autonomous(name="Tip AutoMode", group="Iterative Opmode", preselectTeleOp = "Main Teleop Mode")
public class TipAuto extends LinearOpMode {
    //Motors
    private DcMotor frontLeft = null;
    private DcMotor frontRight = null;
    private DcMotor backLeft = null;
    private DcMotor backRight = null;


    //Timer to measure movement
    private ElapsedTime runtime = new ElapsedTime();

    //Movement speed
    static final double FORWARD_SPEED = 0.2;

    //shooter
    private shooter shooter;

    /**
     * Moves robot forward 1.5 seconds via time
     */
    @Override
    public void runOpMode() {
        //sets motors
        frontLeft = hardwareMap.get(DcMotor.class, "FrontLeft");
        frontRight = hardwareMap.get(DcMotor.class, "FrontRight");
        backLeft = hardwareMap.get(DcMotor.class, "BackLeft");
        backRight = hardwareMap.get(DcMotor.class, "BackRight");

        //shooter initialization
        shooter = new shooter(hardwareMap);

        //set motor direction
        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);

        //press start on driver station
        waitForStart();

        shooter.shoot();
        runtime.reset();
        while (opModeIsActive() && (runtime.seconds() < 5)) {
            telemetry.addData("Path", "Moving: %4.1f S Elapsed", runtime.seconds());
            telemetry.update();
        }

        shooter.index();
        shooter.shoot();
        runtime.reset();
        while (opModeIsActive() && (runtime.seconds() < 5)) {
            telemetry.addData("Path", "Moving: %4.1f S Elapsed", runtime.seconds());
            telemetry.update();
        } 

        //move forward 1.5 sec
        frontLeft.setPower(FORWARD_SPEED);
        frontRight.setPower(FORWARD_SPEED);
        backLeft.setPower(FORWARD_SPEED);
        backRight.setPower(FORWARD_SPEED);
        runtime.reset();
        while (opModeIsActive() && (runtime.seconds() < 1.5)) {
            telemetry.addData("Path", "Moving: %4.1f S Elapsed", runtime.seconds());
            telemetry.update();
        }

        //stops motors
        frontLeft.setPower(0);
        frontRight.setPower(0);
        backLeft.setPower(0);
        backRight.setPower(0);

        telemetry.addData("Path", "huzzah");
        telemetry.update();
        sleep(1000);

    }
}
