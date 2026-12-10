package org.firstinspires.ftc.teamcode.opModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Delivery;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.MecanumDriveTest;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;

@TeleOp(name="Main TeleOp")
public class MainTeleOp extends OpMode {

    private MecanumDriveTest mecanumDrive;
    private Outtake outTake;
    private Intake intake;
    private Delivery delivery;

    @Override
    public void init() {
        intake = new Intake(this);
        outTake = new Outtake(this);
        mecanumDrive = new MecanumDriveTest(this);
        delivery = new Delivery(this);
    }

    @Override
    public void loop() {
        mecanumDrive.mecanumDrive();
        outTake.teleOp();
        intake.teleOp();
        delivery.teleOp();

        telemetry.addData("Driver 1 (Options+A)", "Drive: LY=%.2f LX=%.2f RX=%.2f | Intake: RT=%.2f LT=%.2f",
                gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x, gamepad1.right_trigger, gamepad1.left_trigger);
        telemetry.addData("Driver 2 (Options+B)", "Intake: RT=%.2f LT=%.2f | Delivery: RB=%b LB=%b | Outtake: X=%b",
                gamepad2.right_trigger, gamepad2.left_trigger, gamepad2.right_bumper, gamepad2.left_bumper, gamepad2.x);
    }
}
