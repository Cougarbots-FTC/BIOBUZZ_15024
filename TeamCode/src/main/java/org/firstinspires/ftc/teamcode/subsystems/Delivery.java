
package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

public class Delivery {

    private final OpMode opMode;
    private final DcMotor deliveryMotor;

    private static final double DELIVERY_POWER = 1.0;

    public Delivery(OpMode opMode) {
        this.opMode = opMode;

        deliveryMotor = opMode.hardwareMap.get(
                DcMotor.class, "deliveryMotor");

        deliveryMotor.setDirection(DcMotor.Direction.FORWARD);
        deliveryMotor.setZeroPowerBehavior(
                DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void teleOp() {
        com.qualcomm.robotcore.hardware.Gamepad g2 = opMode.gamepad2;

        boolean deliveryIn = g2 != null && g2.right_bumper;
        boolean deliveryOut = g2 != null && g2.left_bumper;

        double power = 0.0;
        if (deliveryIn && !deliveryOut) {
            power = DELIVERY_POWER;
        } else if (deliveryOut && !deliveryIn) {
            power = -DELIVERY_POWER;
        }

        deliveryMotor.setPower(power);

        opMode.telemetry.addData("Delivery Power", power);
    }

    public void deliveryOn(double power) {
        deliveryMotor.setPower(power);
    }

    public void deliveryOff() {
        deliveryMotor.setPower(0);
    }
}
