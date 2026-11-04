package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

public class MecanumDrive {

    private DcMotor front_left = null;
    private DcMotor front_right = null;
    private DcMotor back_left = null;
    private DcMotor back_right = null;

    private final LinearOpMode opMode;
    private final Gamepad driver1;
    private final Gamepad driver2;
    private final ElapsedTime runtime = new ElapsedTime();

    public MecanumDrive(LinearOpMode opMode) {
        this.opMode = opMode; // Fix: Save LinearOpMode reference
        this.driver1 = opMode.gamepad1;
        this.driver2 = opMode.gamepad2;

        HardwareMap hardwareMap = opMode.hardwareMap;

        front_left   = hardwareMap.get(DcMotor.class, "front_left");
        front_right  = hardwareMap.get(DcMotor.class, "front_right");
        back_left    = hardwareMap.get(DcMotor.class, "back_left");
        back_right   = hardwareMap.get(DcMotor.class, "back_right");

        // Set standard Mecanum motor directions
        front_left.setDirection(DcMotorSimple.Direction.REVERSE);
        back_left.setDirection(DcMotorSimple.Direction.REVERSE);
        front_right.setDirection(DcMotorSimple.Direction.FORWARD);
        back_right.setDirection(DcMotorSimple.Direction.FORWARD);

        autoSetUp();
    }

    public void teleOp() {
        double speed = (driver1 != null && driver1.right_bumper) ? 0.5 : 1.0;

        double vertical = driver1 != null ? driver1.left_stick_y : 0;
        double horizontal = driver1 != null ? driver1.left_stick_x * 1.1 : 0;
        double pivot = driver1 != null ? driver1.right_stick_x : 0;

        double denominator = Math.max(Math.abs(vertical) + Math.abs(horizontal) + Math.abs(pivot), 1);
        double rightFrontPower = (vertical + horizontal + pivot) / denominator * speed;
        double rightBackPower = (vertical - horizontal + pivot) / denominator * speed;
        double leftFrontPower = (vertical - horizontal - pivot) / denominator * speed;
        double leftBackPower = (vertical + horizontal - pivot) / denominator * speed;

        front_left.setPower(leftFrontPower);
        front_right.setPower(rightFrontPower);
        back_left.setPower(leftBackPower);
        back_right.setPower(rightBackPower);
    }

    // Fixed driveForTime to accept milliseconds (e.g. 500 = 0.5 sec)
    public void driveForTime(long milliseconds, double power) {
        setAllPower(power);
        runtime.reset();

        while (opMode.opModeIsActive() && runtime.milliseconds() < milliseconds) {
            opMode.telemetry.addData("Driving", "%d ms", (long) runtime.milliseconds());
            opMode.telemetry.update();
        }

        stop();
    }

    public void strafeForTime(long milliseconds, double power) {
        front_left.setPower(power);
        front_right.setPower(-power);
        back_left.setPower(-power);
        back_right.setPower(power);

        runtime.reset();
        while (opMode.opModeIsActive() && runtime.milliseconds() < milliseconds) {
            opMode.telemetry.addData("Strafing", "%d ms", (long) runtime.milliseconds());
            opMode.telemetry.update();
        }

        stop();
    }

    public void turnForTime(long milliseconds, double power) {
        front_left.setPower(power);
        back_left.setPower(power);
        front_right.setPower(-power);
        back_right.setPower(-power);

        runtime.reset();
        while (opMode.opModeIsActive() && runtime.milliseconds() < milliseconds) {
            opMode.telemetry.addData("Turning", "%d ms", (long) runtime.milliseconds());
            opMode.telemetry.update();
        }

        stop();
    }

    public void stop() {
        setAllPower(0);
    }

    private void setAllPower(double power) {
        front_left.setPower(power);
        front_right.setPower(power);
        back_left.setPower(power);
        back_right.setPower(power);
    }

    public void autoSetUp() {
        DcMotor[] motors = {front_left, front_right, back_left, back_right};
        for (DcMotor motor : motors) {
            motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
    }

    public void encoderDrive(double speed, double leftInches, double rightInches, double countsPerInch) {
        int newLeftTarget = front_left.getCurrentPosition() + (int) (leftInches * countsPerInch);
        int newRightTarget = front_right.getCurrentPosition() + (int) (rightInches * countsPerInch);

        front_left.setTargetPosition(newLeftTarget);
        back_left.setTargetPosition(newLeftTarget);
        front_right.setTargetPosition(newRightTarget);
        back_right.setTargetPosition(newRightTarget);

        front_left.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        front_right.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        back_left.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        back_right.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        setAllPower(Math.abs(speed));

        // Fix: Added wait loop so motor target completes
        while (opMode.opModeIsActive() &&
                (front_left.isBusy() && front_right.isBusy() && back_left.isBusy() && back_right.isBusy())) {
            opMode.telemetry.addData("Encoder Drive", "Running to target");
            opMode.telemetry.update();
        }

        stop();

        front_left.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        front_right.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        back_left.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        back_right.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
}