package org.firstinspires.ftc.teamcode.subsystems;

import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * This is an example minimal implementation of the mecanum drivetrain
 * for demonstration purposes.  Not tested and not guaranteed to be bug free.
 *
 * @author Brandon Gong
 */
@Disabled
public class MecanumDriveTest {

    private DcMotor front_left  = null;
    private DcMotor front_right = null;
    private DcMotor back_left   = null;
    private DcMotor back_right  = null;

    private final OpMode opMode;
    private ElapsedTime runtime = new ElapsedTime();

    public MecanumDriveTest(OpMode opMode) {
        this.opMode = opMode;

        HardwareMap hardwareMap = opMode.hardwareMap;
        // Name strings must match up with the config on the Robot Controller
        // app.
        front_left   = hardwareMap.get(DcMotor.class, "front_left");
        front_right  = hardwareMap.get(DcMotor.class, "front_right");
        back_left    = hardwareMap.get(DcMotor.class, "back_left");
        back_right   = hardwareMap.get(DcMotor.class, "back_right");

        front_left.setDirection(DcMotorSimple.Direction.REVERSE);
        back_left.setDirection(DcMotorSimple.Direction.REVERSE);
        front_right.setDirection(DcMotorSimple.Direction.FORWARD);
        back_right.setDirection(DcMotorSimple.Direction.FORWARD);

        front_right.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        front_left.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        back_right.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        back_left.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void mecanumDrive() {
        Gamepad g1 = opMode.gamepad1;

        double speed = (g1 != null && g1.right_bumper) ? 0.5 : 1.0;

        double vertical = g1 != null ? -g1.left_stick_y : 0;
        double horizontal = g1 != null ? g1.left_stick_x * 1.1 : 0;
        double pivot = g1 != null ? -g1.right_stick_x : 0;

        double denominator = Math.max(Math.abs(vertical) + Math.abs(horizontal) + Math.abs(pivot), 1.0);
        double leftFrontPower = (vertical + horizontal + pivot) / denominator * speed;
        double leftBackPower = (vertical - horizontal + pivot) / denominator * speed;
        double rightFrontPower = (vertical - horizontal - pivot) / denominator * speed;
        double rightBackPower = (vertical + horizontal - pivot) / denominator * speed;

        front_left.setPower(leftFrontPower);
        front_right.setPower(rightFrontPower);
        back_left.setPower(leftBackPower);
        back_right.setPower(rightBackPower);
    }

    public void driveForTime(int seconds, double power) {
        //if (!(opMode instanceof LinearOpMode)) return;
        //LinearOpMode linearOpMode = (LinearOpMode) opMode;
        front_left.setPower(-power);
        front_right.setPower(-power);
        back_left.setPower(-power);
        back_right.setPower(-power);
        //runtime.reset();
        try {
            sleep(seconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        front_left.setPower(0);
        front_right.setPower(0);
        back_left.setPower(0);
        back_right.setPower(0);
       /* while (linearOpMode.opModeIsActive() && runtime.seconds() < seconds) {
            opMode.telemetry.addData("Driving", "%.1f sec", runtime.seconds());
            opMode.telemetry.update();
        }*/

        //stop();
    }

    public void strafeForTime(int seconds, double power) {
        //if (!(opMode instanceof LinearOpMode)) return;
        //LinearOpMode linearOpMode = (LinearOpMode) opMode;

        // Mecanum strafing directions
        front_left.setPower(-power);
        front_right.setPower(power);
        back_left.setPower(power);
        back_right.setPower(-power);
        try {
            sleep(seconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        front_left.setPower(0);
        front_right.setPower(0);
        back_left.setPower(0);
        back_right.setPower(0);
    }

    public void turnForTime(int seconds, double power) {
        //if (!(opMode instanceof LinearOpMode)) return;
        //LinearOpMode linearOpMode = (LinearOpMode) opMode;

        // Turning = left side opposite of right
        front_left.setPower(power);
        back_left.setPower(power);
        front_right.setPower(-power);
        back_right.setPower(-power);
        try {
            sleep(seconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        front_left.setPower(0);
        front_right.setPower(0);
        back_left.setPower(0);
        back_right.setPower(0);

        //runtime.reset();
        /*while (linearOpMode.opModeIsActive() && runtime.seconds() < seconds) {
            opMode.telemetry.addData("Turning", "%.1f sec", runtime.seconds());
            opMode.telemetry.update();
        }

        stop();*/
    }

    public void diagonalForTime(double seconds, double power, boolean forwardRight) {
        if (!(opMode instanceof LinearOpMode)) return;
        LinearOpMode linearOpMode = (LinearOpMode) opMode;

        // Forward-right: front_left + back_right
        if (forwardRight) {
            front_left.setPower(power);
            back_right.setPower(power);
            front_right.setPower(0);
            back_left.setPower(0);
        } else {
            // Forward-left: front_right + back_left
            front_right.setPower(power);
            back_left.setPower(power);
            front_left.setPower(0);
            back_right.setPower(0);
        }

        runtime.reset();
        while (linearOpMode.opModeIsActive() && runtime.seconds() < seconds) {
            opMode.telemetry.addData("Diagonal Move", "%.1f sec", runtime.seconds());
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

}