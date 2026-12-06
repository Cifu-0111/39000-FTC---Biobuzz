package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class MecanumFlower {
    private Servo  servoFlowerLeft;
    private Servo servoFlowerRight;

    public void init(HardwareMap hwMap){

    servoFlowerLeft = hwMap.get(Servo .class, "left_flower");
    servoFlowerRight = hwMap.get(Servo .class, "right_flower");

    }
    public void setFlower(double position) {
        servoFlowerLeft.setPosition(position);
        servoFlowerRight.setPosition(1.0 - position);

    }

}
