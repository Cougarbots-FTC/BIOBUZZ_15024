
package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

public class Delivery {

    private final OpMode opMode;
    private final DcMotor deliveryMotor;
    private final double DELIVERY_POWER = 1;


    public Delivery(OpMode opMode) {
        this.opMode = opMode;

        deliveryMotor = opMode.hardwareMap.get(
                DcMotor.class, "deliveryMotor");

        deliveryMotor.setDirection(DcMotor.Direction.FORWARD);
        deliveryMotor.setZeroPowerBehavior(
                DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void teleOp() {
        com.qualcomm.robotcore.hardware.Gamepad g1 = opMode.gamepad1;
        com.qualcomm.robotcore.hardware.Gamepad g2 = opMode.gamepad2;
        boolean deliveryIn1 = g1 != null && g1.right_bumper;
        boolean deliveryOut1 = g1 != null && g1.left_bumper;

        double power = 0.0;
        if (deliveryIn1 && !deliveryOut1) {
            power = -DELIVERY_POWER;
        } else if (deliveryOut1 && !deliveryIn1) {
            power = DELIVERY_POWER;
        }

        boolean deliveryIn2 = g2 != null && g2.right_bumper;
        boolean deliveryOut2 = g2 != null && g2.left_bumper;
        if (deliveryIn2 && !deliveryOut2) {
            power = -DELIVERY_POWER;
        } else if (deliveryOut2 && !deliveryIn2) {
            power = DELIVERY_POWER;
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
