package org.firstinspires.ftc.teamcode.Class;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp
public class ClassBot extends OpMode {

    ClassBench bench = new ClassBench();
    ElapsedTime totalTime = new ElapsedTime();
    public double x = 0.05;

    @Override
    public void init() {
        bench.init(hardwareMap);
        bench.resetMotors();
        bench.resetArm();
        bench.armMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        telemetry.addData("Arm Status:", "A1 Moving to safe");
        telemetry.update();
        while(true) {
            bench.armMotor.setPower(-0.3);
            if (bench.touchSensor.isPressed()) {
                break;
            }
        }
        bench.moveClaw("closed");
    }

    public void start() {
        bench.resetArm();
        bench.armMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        telemetry.addData("Arm Status:", "A2 Moving to Travel");
        telemetry.addData("Robot Status:", "P1 Moving Forward");
        telemetry.update();
        bench.moveArm(35);
        bench.move(bench, 61, "straight");
        halt();

        telemetry.addData("Robot Status:", "P2 Pivot Turn Right");
        telemetry.update();
        bench.move(bench, 90, "pivotRight");
        halt();

        telemetry.addData("Arm Status:", "A3 Lower To Grasp");
        telemetry.addData("Robot Status:", "P3 Moving Forward");
        telemetry.update();
        bench.move(bench, 31, "straight");
        bench.moveArm(0);
        halt();

        telemetry.addData("Arm Status:", "A4 Grip Open");
        telemetry.update();
        bench.moveClaw("open");
        halt(3);

        telemetry.addData("Arm Status:", "A5 Grip Closed");
        telemetry.update();
        bench.moveClaw("closed");
        halt(0.5);

        telemetry.addData("Arm Status:", "A6 Moving To Travel");
        telemetry.addData("Robot Status:", "P4 Moving Back");
        telemetry.update();
        bench.moveArm(35);
        bench.move(bench, -31, "straight");
        halt();

        telemetry.addData("Robot Status:", "P5 Left Pivot");
        telemetry.update();
        bench.move(bench, -90, "pivotRight");
        halt();

        telemetry.addData("Arm Status:", "A7 Delivery");
        telemetry.addData("Robot Status:", "P6 Moving Forward");
        telemetry.update();
        bench.moveArm(70);
        bench.move(bench, 31, "straight");
        halt();

        telemetry.addData("Robot Status:", "P7 Stopped");
        telemetry.update();
        bench.moveClaw("open");
        halt(0.5);

        telemetry.speak("Thank You");
    }

    @Override
    public void loop() {
        telemetry();
    }

    public void telemetry () {
        bench.getPositions();

//        telemetry.addData("Elapsed Time", totalTime.time());
//        telemetry.addData("Left Power", bench.leftMotorPower);
//        telemetry.addData("Right Power", bench.rightMotorPower);
////        telemetry.addData("Target Distance", bench.targetDistance);
//        telemetry.addData("Left Distance", bench.leftDistance);
//        telemetry.addData("Right Distance", bench.rightDistance);
////        telemetry.addData("Target Ticks", bench.targetTicks);
//        telemetry.addData("Left Ticks", bench.leftTicks);
//        telemetry.addData("Right Ticks", bench.rightTicks);
//
//        telemetry.addData("Left Target Ticks", bench.leftTargetTicks);
//        telemetry.addData("Right Target Ticks", bench.rightTargetTicks);
//
//        telemetry.addData("Current Power", x);
//
//        telemetry.addData("ArmTargetTicks", bench.armTargetTicks);
//        telemetry.addData("Arm Ticks/Degree", bench.armTicksPerDegree);
//        telemetry.addData("Arm Position", bench.armMotor.getCurrentPosition());
//
//        telemetry.addData("Touch Sensor", bench.touchSensor.isPressed());

        telemetry.update();
    }

    public void halt() {
        int i = 0;
        x = 0.05;

        while (!bench.done) {
            telemetry();
            if (((bench.leftTicks >= bench.leftTargetTicks - 5) && (bench.leftTicks <= bench.leftTargetTicks + 5)) && ((bench.rightTargetTicks - 5 <= bench.rightTicks) && (bench.rightTargetTicks + 5 >= bench.rightTicks)) && (bench.armTargetTicks - 5 <= bench.armMotor.getCurrentPosition()) && (bench.armTargetTicks + 5 >= bench.armMotor.getCurrentPosition())) {
                bench.done = true;
            }

//            if (bench.leftTicks >= i || bench.rightTicks >= i) {
//                if (x < bench.power) {
//                    x += 0.05;
//
//                    bench.leftMotor.setPower(x);
//                    bench.rightMotor.setPower(x);
//
//                    i += 2;
//                }
//            }
//            halt(0.1);
        }
    }

    public void halt(double sec) {
        ElapsedTime stopTime = new ElapsedTime();

        while (stopTime.time() < sec) {
            telemetry();
        }
    }
}
