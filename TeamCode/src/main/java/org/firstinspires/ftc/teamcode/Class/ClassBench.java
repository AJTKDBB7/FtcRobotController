package org.firstinspires.ftc.teamcode.Class;

import static java.lang.Math.round;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.TouchSensor;

public class ClassBench {
    public static double leftMotorPower, rightMotorPower, targetDistance, leftDistance, leftTargetDistance, rightDistance, rightTargetDistance;
    public static double leftTicks, rightTicks, targetTicks, wheelDiameter = 9, width = 30, power = 0.3, ticksPerRotation, wheelCircumference;
    public static double motorRatio = 28, gears = 1.6, cmPerTick, leftTargetTicks = 0, rightTargetTicks = 0, degree, internalRatio = 5.33 * 3.61;
    public static double targetDistanceAngle, targetTicksAngle, coreMotorRatio = 288, armLength = 14.875, armGears = (double)125/45, armTicksPerDegree, armTargetTicks;
    public static boolean done;
    public static DcMotor leftMotor, rightMotor, armMotor;
    public static Servo clawServo;
    public static TouchSensor touchSensor;

    public void init(HardwareMap hwMap) {
        leftMotor = hwMap.get(DcMotor.class, "left_motor");
        rightMotor = hwMap.get(DcMotor.class, "right_motor");
        armMotor = hwMap.get(DcMotor.class, "arm_motor");
        clawServo = hwMap.get(Servo.class, "claw_servo");
        touchSensor = hwMap.get(TouchSensor.class, "touch_sensor");

        leftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        armMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        armMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        leftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void math() {
        wheelCircumference = Math.PI * wheelDiameter;
        ticksPerRotation = motorRatio * internalRatio * gears;
        cmPerTick = ticksPerRotation / wheelCircumference;

        degreeToTicks();
    }

    public void getPositions() {
        leftDistance = leftMotor.getCurrentPosition() * cmPerTick;
        rightDistance = rightMotor.getCurrentPosition() * cmPerTick;

        leftTicks = leftMotor.getCurrentPosition();
        rightTicks = rightMotor.getCurrentPosition();
    }

    public void degreeToTicks() {
        targetDistanceAngle = Math.PI * width / (360/degree);
        targetDistance = degree;
        targetTicks = targetDistance * cmPerTick;
        targetTicksAngle = targetDistanceAngle * cmPerTick;
    }

    public void move(ClassBench bench, int degrees, String direction) {
        resetMotors();
        done = false;

        degree = degrees;
        bench.math();

        if (direction.equals("straight")) {
            leftTargetTicks = targetTicks;
            rightTargetTicks = targetTicks;
        }
        else if (direction.equals("spinLeft")) {
            leftTargetTicks = -(targetTicksAngle);
            rightTargetTicks = targetTicksAngle;
        }
        else if (direction.equals("spinRight")) {
            rightTargetTicks = -(targetTicksAngle);
            leftTargetTicks = targetTicksAngle;
        }
        else if (direction.equals("pivotLeft")) {
            leftTargetTicks = 0;
            rightTargetTicks = targetTicksAngle * 2;
        }
        else if (direction.equals("pivotRight")) {
            leftTargetTicks = targetTicksAngle * 2;
            rightTargetTicks = 0;
        }

        leftMotorPower = power;
        rightMotorPower = power;

        startMoving();
    }

    public void moveArm(int targetDegree) {

        armTicksPerDegree = coreMotorRatio * armGears / 360;
        armTargetTicks = targetDegree * armTicksPerDegree;

        armMotor.setTargetPosition((int) Math.round(armTargetTicks));
        armMotor.setPower(.3);
        armMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public void moveClaw(String state) {

        if (state.equals("open")) {
            clawServo.setPosition(0.5);
        }
        else if (state.equals("closed")) {
            clawServo.setPosition(0.25);
        }
    }

    public void startMoving() {
        leftMotor.setTargetPosition((int)leftTargetTicks);
        rightMotor.setTargetPosition((int)rightTargetTicks);

        leftMotor.setPower(leftMotorPower);
        rightMotor.setPower(rightMotorPower);

        leftMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public void resetMotors() {
        leftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }

    public void resetArm() {
        armMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }
}
