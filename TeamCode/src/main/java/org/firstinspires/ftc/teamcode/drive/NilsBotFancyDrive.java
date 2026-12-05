package org.firstinspires.ftc.teamcode.drive;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDCoefficients;

public class NilsBotFancyDrive {
    //motors and such
    private DcMotorEx frontLeftDrive;
    private DcMotorEx frontRightDrive;
    private DcMotorEx backLeftDrive;
    private DcMotorEx backRightDrive;
    private PIDCoefficients pid = new PIDCoefficients(NilsBotConstants.Kp, NilsBotConstants.Ki, NilsBotConstants.Kd);

    //map hardware and such blup
    //blup blup
    public NilsBotFancyDrive(HardwareMap hardwareMap){
        frontLeftDrive = hardwareMap.get(DcMotorEx.class, NilsBotConstants.frontLeftDriveConstant);
        backRightDrive = hardwareMap.get(DcMotorEx.class, NilsBotConstants.backRightDriveConstant);
        frontRightDrive = hardwareMap.get(DcMotorEx.class, NilsBotConstants.frontRightDriveConstant);
        backLeftDrive = hardwareMap.get(DcMotorEx.class, NilsBotConstants.backLeftDriveConstant);
//        frontLeftDrive.setPIDCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pid);
//        backRightDrive.setPIDCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pid);
//        frontRightDrive.setPIDCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pid);
//        backLeftDrive.setPIDCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pid);
    }

    // Proportional check Integral false Derivative false DEPRECATED
    /*
    public double PID(double speed, DcMotorEx motor){
        //Proportional
        Double Kp = NilsBotConstants.Kp;
        Double processVariable = motor.getVelocity();
        Double error = speed - processVariable;
        Double proportional = Kp * error;

        //Integral WIP
        Double Ki = NilsBotConstants.Ki;
        Double integral = Ki;

        //Derivative WIP
        Double Kd = NilsBotConstants.Kd;
        Double dih = ConstantRule(error) / ConstantRule(speed);
        Double derivative = Kd * dih;
        return proportional + integral + derivative;
    }
    */
    //ALL DIRECTIONAL DRIVE RAHHHH
    public void drive (double motorX, double motorY){
            double powerX = motorX;
            double powerY = motorY;
            double powerConstant = Math.atan2(powerX, powerY);
            double pi = Math.PI;

            double finalX = (Math.sin(powerConstant + (pi / 4)));
            double finalY = (Math.cos(powerConstant + (pi / 4)));

            if(finalX < 0){
                powerX *= -1;
            }
            if(finalY < 0){
                powerY *= -1;
            }

            if(powerX == 0){
                finalX *= powerY;
                finalY *= powerY;

            }
            if(powerY == 0) {
                finalY *= powerX;
                finalX *= powerX;
            }

            frontLeftDrive.setPower(finalX);
            backRightDrive.setPower(finalX);
            frontRightDrive.setPower(finalY);
            backLeftDrive.setPower(finalY);
    }

    //this one rotates
    public void rotate (Double direction){
        //Power
        frontLeftDrive.setPower(direction);
        backRightDrive.setPower(-direction);
        frontRightDrive.setPower(-direction);
        backLeftDrive.setPower(direction);
    }
}
