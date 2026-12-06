package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class RobotTeleOp extends OpMode{

    //DRIVE
    MecanumDrive drive = new MecanumDrive();
    MecanumIndexer indexer = new MecanumIndexer();
    MecanumFlower flower = new MecanumFlower();
    private OdometrySubsystem odometry;

    //Variables
    double forward, strafe, rotate;

    //Indexer, blocker et flower
    boolean indexerOn = false;
    boolean lastA = false;
    boolean blockerOn = false;
    boolean lastUp = false;
    boolean flowerDown = false;
    boolean lastDown = false;

    //Alliance
    boolean isRedAlliance = false;

    //AprilTag
    AprilTags  aprilTagWebcam = new AprilTags();

        @Override
        public void init(){
            odometry = new OdometrySubsystem(hardwareMap);
            drive.init(hardwareMap);
            indexer.init(hardwareMap);
            flower.init(hardwareMap);
            aprilTagWebcam.init(hardwareMap, telemetry);
        }

        @Override
        public void init_loop(){
            //Selection de alliance pendant INIT
                if (gamepad1.x){
                    isRedAlliance = true;
                }
                if (gamepad1.y){
                    isRedAlliance = false;
                }

            telemetry.addData(
                    "Alliance",
                    isRedAlliance ? "RED" : "BLUE");
            telemetry.addLine("X = RED | Y = BLUE");
            telemetry.update();
        }


        @Override
        public void loop(){
            //Odometry
            odometry.update();

            telemetry.addData("X (mm)", odometry.getX());
            telemetry.addData("Y (mm)", odometry.getY());
            telemetry.addData("Heading (deg)", Math.toDegrees(odometry.getHeading()));

            //AprilTags Webcam
            aprilTagWebcam.update();
                if (isRedAlliance){
                    //Red Alliance: IDs du 30 au 37
                    aprilTagWebcam.displayTagsInRange(30, 37);
                }
                else {
                    //Blue Alliance: IDs du 38 au 45
                    aprilTagWebcam.displayTagsInRange(38, 45);
                }
            telemetry.update();

            //Indexer
                if (gamepad1.a && !lastA){ //si on a clique sur A: A = true & lastA = false, !lastA = true (true & true = compatible)
                    indexerOn = !indexerOn; //intake = off, si on a clique intake = on
                }
            lastA = gamepad1.a;
                if (indexerOn) {
                    indexer.setMotorSpeed(1.0);//on
                }
                else {
                    indexer.setMotorSpeed(0.0);//off
                }

            //Blocker
            if (gamepad1.dpad_up && !lastUp){
                blockerOn = !blockerOn;
            }
            lastUp = gamepad1.dpad_up;
            if (blockerOn) {
                indexer.setServoBlocker(1.0);//on
            }
            else {
                indexer.setServoBlocker(0.0);//off
            }


            // Flower

            if (gamepad1.dpad_down && !lastDown) {
                flowerDown = !flowerDown;
            }

            lastDown = gamepad1.dpad_down;

            if (flowerDown) {
                flower.setFlower(1.0);
            }
            else {
                flower.setFlower(0.0);
            }

            // Field Oriented
            forward = -gamepad1.left_stick_y;
            strafe = gamepad1.left_stick_x;
            rotate = gamepad1.right_trigger - gamepad1.left_trigger;

            drive.driveFieldRelative(
                    forward,
                    strafe,
                    rotate,
                    odometry.getHeading()
            );

        }
}



