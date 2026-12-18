package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;


@TeleOp(name = "Mecanum TeleOp", group = "TeleOp")
public class MecanumTeleOp extends LinearOpMode {
  
  private DcMotor backLeft; 
  private DcMotor frontLeft;
  private DcMotor backRight;
  private DcMotor frontRight;
  private DcMotorEx flywheel = null;
  private DcMotorEx flywheel2 = null;
  private DcMotor intake;
  private DcMotor intake2;
  private Servo servo;
  private Servo bulldozer1;
  private Servo bulldozer2
  
  @Override
  public void runOpMode(){
   
   telemetry.addLine("Press PLAY");
   telemetry.update();
   
   backLeft = hardwareMap.get(DcMotor.class, "backLeft");
   frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
   backRight = hardwareMap.get(DcMotor.class, "backRight");
   frontRight = hardwareMap.get(DcMotor.class, "frontRight");
   
   intake = hardwareMap.get(DcMotor.class, "intake");
   intake2 = hardwareMap.get(DcMotor.class,"intake2");
   servo = hardwareMap.get(Servo.class, "servo");
   bulldozer1 = hardwareMap.get(Servo.class, "bulldozer1");
   bulldozer2 = hardwareMap.get(Servo.class, "bulldozer2");
    
   flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
   flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
   flywheel2 = hardwareMap.get(DcMotorEx.class, "flywheel2");
   flywheel2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
   
   backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
   frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
   backRight.setDirection(DcMotorSimple.Direction.FORWARD);
   frontRight.setDirection(DcMotorSimple.Direction.FORWARD);
   flywheel2.setDirection(DcMotorEx.Direction.FORWARD);
   
   backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
   frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
   backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
   frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
   
   flywheel.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
   flywheel2.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
   
   intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
   intake2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
   
   double servoPosition = 0.1;
   
   waitForStart();
   
   while (opModeIsActive()){
    
    
    telemetry.addLine("Robot Should Be Running. If Not, It Is A Hardware Problem");
    telemetry.update();
    
    double power = 0.3;
    
    double strafe = gamepad1.left_stick_x;
    double forward =  -gamepad1.left_stick_y * 0.1; 
    double turn = gamepad1.right_stick_x;
    
    if (gamepad2.rightBumperWasPressed()){
     servoPosition += 1;
    }
    
    if (gamepad2.leftBumperWasPressed()){
     servoPosition -= 1;
    }
    
    if (servoPosition > (1)){
     servoPosition = 1;
    }
    
    else if (servoPosition < (0)){
     servoPosition = 0;
    }

     
    servo.setPosition (servoPosition);
    
    if (gamepad1.a){
     
     strafe = gamepad1.left_stick_x * 0.05;
     forward =  -gamepad1.left_stick_y * 0.03; 
     turn = gamepad1.right_stick_x * 0.05;
     }
    
    else if (gamepad2.a){ 
     flywheel.setVelocity(-500);
     flywheel2.setVelocity(-500);
     
    }
    
    else if (gamepad2.b){
     flywheel.setVelocity(1250);
     flywheel2.setVelocity(-1300);
    }
    
    else if (gamepad2.y){
     flywheel.setVelocity(1150);
     flywheel2.setVelocity(-1200);
    }
    
    if (gamepad2.x){
     flywheel.setVelocity(0);
     flywheel2.setVelocity(0);
    }
    
    if( gamepad2.left_stick_y >0.5){
     intake.setPower(-1);
    }
    
    else if (gamepad2.left_stick_y <-0.5){
     intake.setPower(1);
    }
    
    else intake.setPower(0);
    
    if( gamepad2.right_stick_y >0.5){
     intake2.setPower(-1);
    }
     
     else if (gamepad2.right_stick_y <-0.5){
      intake2.setPower(1);
    }
    
    else intake2.setPower(0);
    
    if (gamepad1.x){
     
      if (gamepad1.a){ 
     flywheel.setVelocity(-500);
     flywheel2.setVelocity(-500);
     
    }
    
    else if (gamepad1.y){
     flywheel.setVelocity(1150);
     flywheel2.setVelocity(-1200);
    }
    
    if (gamepad1.b){
     flywheel.setVelocity(0);
     flywheel2.setVelocity(0);
    }
    
    while (gamepad1.right_trigger > 0.5){
     intake.setPower(1);
     intake2.setPower(1);
    }
    
    while (gamepad1.left_trigger > 0.5){
     intake.setPower(-1);
     intake2.setPower(-1);
    }
    
    if (gamepad1.rightBumperWasPressed()){
     servoPosition += 1;
    }
    
    if (gamepad1.leftBumperWasPressed()){
     servoPosition -= 1;
    }
    
    if (servoPosition > (1)){
     servoPosition = 1;
    }
    
    else if (servoPosition < (0)){
     servoPosition = 0;
    }
     }

    
    double denom = Math.max(Math.abs(forward) + Math.abs(strafe) + Math.abs(turn), 0.1);
    
    frontLeft.setPower((forward + strafe + turn) / denom);
    backLeft.setPower((forward - strafe + turn) / denom);
    frontRight.setPower((forward - strafe - turn) / denom);
    backRight.setPower((forward + strafe - turn) / denom);
    
    
   }
  } 
 }






 


