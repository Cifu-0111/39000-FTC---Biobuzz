package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class MecanumIndexer {
private DcMotor motorIndexerLeft;//left
private DcMotor motorIndexerRight;//right
private Servo servoBlocker; //ball stopper


public void init(HardwareMap hwMap){
    //touch sensor code

    //DC motor
      motorIndexerLeft = hwMap.get(DcMotor.class, "left_indexer");
      motorIndexerLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

      motorIndexerRight = hwMap.get(DcMotor.class, "right_indexer");
      motorIndexerRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

      servoBlocker = hwMap.get(Servo .class, "servo_blocker");

}
public void setMotorSpeed(double speed){
    motorIndexerLeft.setPower(speed);
    motorIndexerRight.setPower(-speed);
}
    public void setServoBlocker(double position) {

        servoBlocker.setPosition(position);
    }

}
