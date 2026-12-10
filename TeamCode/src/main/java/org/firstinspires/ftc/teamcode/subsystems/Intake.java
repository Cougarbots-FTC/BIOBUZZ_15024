
package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

public class Intake {

    private final DcMotor intakeMotor1;
    private final OpMode opMode;

    private static final double INTAKE_POWER = 1.0;
    private static final double REVERSE_POWER = -1.0;
    private static final double TRIGGER_THRESHOLD = 0.1;

    public Intake(OpMode opMode) {
        this.opMode = opMode;
        intakeMotor1 = opMode.hardwareMap.get(
                DcMotor.class, "intakeMotor");

        intakeMotor1.setDirection(DcMotor.Direction.FORWARD);
        intakeMotor1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intakeMotor1.setZeroPowerBehavior(
                DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void teleOp() {
        com.qualcomm.robotcore.hardware.Gamepad g1 = opMode.gamepad1;
        com.qualcomm.robotcore.hardware.Gamepad g2 = opMode.gamepad2;

        boolean g1In = g1 != null && g1.right_trigger > TRIGGER_THRESHOLD;
        boolean g1Out = g1 != null && g1.left_trigger > TRIGGER_THRESHOLD;

        boolean g2In = g2 != null && g2.right_trigger > TRIGGER_THRESHOLD;
        boolean g2Out = g2 != null && g2.left_trigger > TRIGGER_THRESHOLD;

        boolean intakeIn = g1In || g2In;
        boolean intakeOut = g1Out || g2Out;

        if (intakeIn && !intakeOut) {
            intakeMotor1.setPower(INTAKE_POWER);
        } else if (intakeOut && !intakeIn) {
            intakeMotor1.setPower(REVERSE_POWER);
        } else {
            intakeMotor1.setPower(0);
        }
    }

    public void intakeOn(double power) {
        intakeMotor1.setPower(
                Math.max(-1.0, Math.min(1.0, power)));
    }

    public void intakeOff() {
        intakeMotor1.setPower(0);
    }

    // Run delivery motor during autonomous shooting
    public void deliveryOn(double power) {
        intakeMotor1.setPower(
                Math.max(-1.0, Math.min(1.0, power)));
    }

    // Stop delivery motor
    public void deliveryOff() {
        intakeMotor1.setPower(0);
    }
}
