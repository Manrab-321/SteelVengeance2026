//DO NOT USE UNDER ANY CIRCUMSTANCES... ROBOT WILL CRASH
//------------------------------------------------------


/*
Copyright 2026 FIRST Tech Challenge Team 24142

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
associated documentation files (the "Software"), to deal in the Software without restriction,
including without limitation the rights to use, copy, modify, merge, publish, distribute,
sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all copies or substantial
portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
*/
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;


@Autonomous

public class Auto extends LinearOpMode { 
 
 private DcMotor backLeft; 
 private DcMotor frontLeft;
 private DcMotor backRight;
 private DcMotor frontRight;
 private DcMotorEx flywheel = null;
 private DcMotor intake;
 private DcMotor intake2;

 @Override
 
 
 public void runOpMode() {
  telemetry.addData("Status", "Initialized");
  telemetry.update();
  
  waitForStart();
  
  while (opModeIsActive()) {
    telemetry.addData("Status", "Running");
    telemetry.update();
    
    telemetry.addLine("Press PLAY If Hardware Has ALL The Problems");
    telemetry.update();
    
    backLeft = hardwareMap.get(DcMotor.class, "backLeft");
    frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
    backRight = hardwareMap.get(DcMotor.class, "backRight");
    frontRight = hardwareMap.get(DcMotor.class, "frontRight");
    
    flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
    intake = hardwareMap.get(DcMotor.class, "intake");
    intake2 = hardwareMap.get(DcMotor.class, "intake2");
    flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    
    backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
    frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
    backRight.setDirection(DcMotorSimple.Direction.FORWARD);
    frontRight.setDirection(DcMotorSimple.Direction.FORWARD);
    
    flywheel.setDirection(DcMotorSimple.Direction.FORWARD);
    intake.setDirection(DcMotorSimple.Direction.FORWARD);
    intake2.setDirection(DcMotorSimple.Direction.FORWARD);
    
    backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    
    flywheel.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
    intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    intake2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    
    telemetry.addLine("Robot Should Be Running. If Not, It Is A Hardware Problem");
    telemetry.update();
    
    double power = 0.3;
    
    double strafe = gamepad1.left_stick_x;
    double forward =  -gamepad1.left_stick_y * 0.1; 
    double turn = gamepad1.right_stick_x;
    
    double denom = Math.max(Math.abs(forward) + Math.abs(strafe) + Math.abs(turn), 0.1);
    
    frontLeft.setPower((forward + strafe + turn) / denom);
    backLeft.setPower((forward - strafe + turn) / denom);
    frontRight.setPower((forward - strafe - turn) / denom);
    backRight.setPower((forward + strafe - turn) / denom);
    
    flywheel.setVelocity(1100);
    
    sleep (3000);
    
    frontLeft.setPower(0.095);
    backLeft.setPower(0.095);
    frontRight.setPower(0.095);
    backRight.setPower(0.095);
    
    if (flywheel.getVelocity() > 1099){
    
    
    
    flywheel.setVelocity(1100);
    
    sleep (5000);
    
    frontLeft.setPower(0.0);
    backLeft.setPower(0.0);
    frontRight.setPower(0.0);
    backRight.setPower(0.0);
    
    intake2.setPower(1);
    intake.setPower(1);
    
    sleep (5000);
    }
    
    flywheel.setPower(0.0);
    intake.setPower(0.0);
    intake2.setPower(0.0);
    
    frontLeft.setPower(-0.3);
    backLeft.setPower(-0.3);
    frontRight.setPower(-0.3);
    backRight.setPower(-0.3);
    
    sleep (600);
    
    frontLeft.setPower(-0.3);
    backLeft.setPower(-0.3);
    frontRight.setPower(0.3);
    backRight.setPower(0.3);
    
    sleep (1300);
    
    frontLeft.setPower(0.5);
    backLeft.setPower(0.5);
    frontRight.setPower(0.5);
    backRight.setPower(0.5);
    
    intake.setPower(0.5);
    intake2.setPower(0.05);
    
    sleep (1500);
    
    frontLeft.setPower(-0.5);
    backLeft.setPower(-0.5); 
    frontRight.setPower(-0.5);
    backRight.setPower(-0.5);
    
    intake.setPower(0);
    intake.setPower(0);
    
    sleep (1500);
    
    frontLeft.setPower(0.3);
    backLeft.setPower(0.3);
    frontRight.setPower(-0.3);
    backRight.setPower(-0.3);
    
    sleep (1300);
    
    frontLeft.setPower(0.0);
    backLeft.setPower(0.0);
    frontRight.setPower(0.0);
    backRight.setPower(0.0);
    
    intake.setPower(1);
    intake2.setPower(1);
    
    sleep (4000);
    
    flywheel.setVelocity(0.0);
    intake.setPower(0.0);
    intake2.setPower(0.0);
    
    frontLeft.setPower(-0.3);
    backLeft.setPower(0.3);
    frontRight.setPower(0.3);
    backRight.setPower(-0.3);
    
    sleep (2940);
    
    frontLeft.setPower(0.5);
    backLeft.setPower(0.5);
    frontRight.setPower(0.5);
    backRight.setPower(0.5);
    
    sleep (3500);
    
    frontLeft.setPower(0.0);
    backLeft.setPower(0.0);
    frontRight.setPower(0.0);
    backRight.setPower(0.0);
    }
  }
}




