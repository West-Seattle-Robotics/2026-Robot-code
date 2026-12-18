package org.firstinspires.ftc.teamcode.drivebase;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class MecanumDrive
{
    //Motors
    private DcMotor frontLeft, frontRight, backLeft, backRight;

    IMU imu;

    /**
     * Maps motors
     * IMU initialization
     * Reverses left motors
     */
    public MecanumDrive (HardwareMap hardwareMap)
    {

        frontLeft = hardwareMap.get(DcMotor.class, "FrontLeft");
        frontRight = hardwareMap.get(DcMotor.class, "FrontRight");
        backLeft = hardwareMap.get(DcMotor.class, "BackLeft");
        backRight = hardwareMap.get(DcMotor.class, "BackRight");

        //TODO: figure out the issue with DriveConstants
        /*
        frontLeft = hardwareMap.get(DcMotor.class, DriveConstants.frontLeft);
        frontRight = hardwareMap.get(DcMotor.class, DriveConstants.frontRight);
        backLeft = hardwareMap.get(DcMotor.class, DriveConstants.backLeft);
        backRight = hardwareMap.get(DcMotor.class, DriveConstants.backRight);
         */

        //Mirroring might be an issue
        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);

        //IMU stuff
        imu = hardwareMap.get(IMU.class, "imu");
        //Logo position, change as needed
        RevHubOrientationOnRobot.LogoFacingDirection logoDirection = RevHubOrientationOnRobot.LogoFacingDirection.LEFT;
        //USB position, change as needed
        RevHubOrientationOnRobot.UsbFacingDirection usbDirection = RevHubOrientationOnRobot.UsbFacingDirection.UP;
        //RevHubOrientation stuff
        RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(logoDirection, usbDirection);
        //Initialize IMU based on the revhub orientation
        imu.initialize(new IMU.Parameters(orientationOnRobot));

    }

    /**
     * Moves robot based on robot's orientation
     * Left joystick controls front/back/left/right - (relative to robot's position)
     * Right joystick controls rotation
     *
     * @param leftX left joystick x-axis value, strafing
     * @param leftY left joystick y-axis value, forward/backward
     * @param rightX right joystick x-axis value, rotation
     *
     * NOTE: diagonal motors should move the same direction for strafing
     */
    public void drive(double leftX, double leftY, double rightX)
    {
        //Power for each motor
        double frontLeftPower = leftX + leftY + rightX;
        double backLeftPower = -leftX + leftY + rightX;
        double frontRightPower = -leftX + leftY - rightX;
        double backRightPower = leftX + leftY - rightX;

        /*
        - ratioMaintainer maintains the power ratio between motors if power exceeds 1.0 or -1.0
        - prevents greater values from getting clamped(I think)
         */
        double ratioMaintainer = 1.0;
        ratioMaintainer = Math.max(ratioMaintainer, Math.abs(frontLeftPower));
        ratioMaintainer = Math.max(ratioMaintainer, Math.abs(backRightPower));
        ratioMaintainer = Math.max(ratioMaintainer, Math.abs(frontRightPower));
        ratioMaintainer = Math.max(ratioMaintainer, Math.abs(backLeftPower));


        /*
        Sets power to each motor
        Scale with ratioMaintainer if necessary
         */
        frontLeft.setPower(frontLeftPower / ratioMaintainer);
        backRight.setPower(backRightPower / ratioMaintainer);
        frontRight.setPower(frontRightPower / ratioMaintainer);
        backLeft.setPower(backLeftPower / ratioMaintainer);
    }

    /**
     * DOES NOT WORK
     * Drive the robot based on the field instead of the robot
     * @param leftX left joystick x-axis value, strafing
     * @param leftY left joystick y-axis value, forward/backward
     * @param rightX right joystick x-axis value, rotation
     */
    public void fieldDrive(double leftX, double leftY, double rightX)
    {
        //converts to radians?
        double heading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);

        //rotate hopefully
        double newLeftX = leftX * Math.cos(heading) + leftY * Math.sin(heading);
        double newLeftY = -leftX * Math.sin(heading) + leftY * Math.cos(heading);

        drive(newLeftX, newLeftY, rightX);
    }
/*
    public void fieldDrive(double leftX, double leftY, double rightX)
    {
        double theta = Math.atan2(leftY, leftX);
        double r = Math.hypot(leftX, leftY);

        //get current angle, then rotate theta based on where robot is facing
        theta = AngleUnit.normalizeRadians(theta - imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS));

        double newLeftY = r * Math.sin(theta);
        double newLeftX = r * Math.cos(theta);
        drive(newLeftX, newLeftY, rightX);
    }

 */
}
