package org.firstinspires.ftc.teamcode.Class;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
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

        bench.moveClaw("closed");
        bench.resetArm();
//        bench.moveArm(-20);
    }

    public void start() {
        bench.resetArm();
        bench.moveArm(35);
        bench.move(bench, 61, "straight");
        halt();
        bench.move(bench, 90, "pivotRight");
        halt();
        bench.move(bench, 31, "straight");
        halt();
        bench.moveArm(0);
        halt();
        bench.moveClaw("open");
        halt(3);
        bench.moveClaw("closed");
        halt(0.5);
        bench.moveArm(35);
        bench.move(bench, -31, "straight");
        halt();
        bench.move(bench, -90, "pivotRight");
        halt();
        bench.moveArm(70);
        bench.move(bench, 31, "straight");
        halt();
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

        telemetry.addData("Elapsed Time", totalTime.time());
        telemetry.addData("Left Power", bench.leftMotorPower);
        telemetry.addData("Right Power", bench.rightMotorPower);
//        telemetry.addData("Target Distance", bench.targetDistance);
        telemetry.addData("Left Distance", bench.leftDistance);
        telemetry.addData("Right Distance", bench.rightDistance);
//        telemetry.addData("Target Ticks", bench.targetTicks);
        telemetry.addData("Left Ticks", bench.leftTicks);
        telemetry.addData("Right Ticks", bench.rightTicks);

        telemetry.addData("Left Target Ticks", bench.leftTargetTicks);
        telemetry.addData("Right Target Ticks", bench.rightTargetTicks);

        telemetry.addData("Current Power", x);

        telemetry.addData("ArmTargetTicks", bench.armTargetTicks);
        telemetry.addData("Arm Ticks/Degree", bench.armTicksPerDegree);
        telemetry.addData("Arm Position", bench.armMotor.getCurrentPosition());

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
            halt(0.1);
        }
    }

    public void halt(double sec) {
        ElapsedTime stopTime = new ElapsedTime();

        while (stopTime.time() < sec) {
            telemetry();
        }
    }
}
