package org.firstinspires.ftc.teamcode.opModes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.MecanumDrive;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;

@Autonomous(name = "Buzzball Shooting Auto")
public class buzzBoomAuto extends LinearOpMode {

    private Servo intakeLatch;
    private MecanumDrive drive;
    private Outtake outtake;

    private Intake intake;

    // Turn calibration
    private static final double TURN_POWER = 0.2;
    private static final long TURN_LEFT_MS = 430;
    private static final long TURN_RIGHT_MS = 450;

    @Override
    public void runOpMode() {

        // Initialize hardware
        intakeLatch = hardwareMap.get(
                Servo.class, "intakeLatch");

        drive = new MecanumDrive(this);
        outtake = new Outtake(this);
        intake = new Intake(this);
        // Initial positions
        // intakeLatch.setPosition(1.0);
        outtake.resetKickAuto();
        outtake.shootOff();

        telemetry.addLine("Buzz Shooting Auto Ready");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {

            // STEP 1: Drop latch
            intakeLatch.setPosition(2.0);
            sleep(500);

            // STEP 2: Turn LEFT toward goal
            drive.turnForTime(TURN_LEFT_MS, TURN_POWER);

            sleep(300);

            // STEP 1: Start shooter
            outtake.shootOn(1525);

// Allow shooter to reach speed
            sleep(2000);


// BALL 1
            intake.deliveryOn(1.0);
            sleep(100);

            intake.deliveryOff();

            sleep(300);

            outtake.kickAuto();
            sleep(500);
            outtake.resetKickAuto();

            sleep(1500);


// BALL 2
            intake.deliveryOn(1.0);
            sleep(400);

            intake.deliveryOff();

            sleep(300);

            outtake.kickAuto();
            sleep(500);
            outtake.resetKickAuto();

            sleep(1500);


// BALL 3
            intake.deliveryOn(1.0);
            sleep(400);

            intake.deliveryOff();

            sleep(300);

            outtake.kickAuto();
            sleep(500);
            outtake.resetKickAuto();

            sleep(2000);


// STEP 4: Stop shooter
            outtake.shootOff();
            intake.deliveryOff();
            intake.intakeOff();

            // STEP 7: Return to original heading
            drive.turnForTime(390, -TURN_POWER);

            sleep(300);

// STEP 8: Very slight strafe RIGHT
            drive.strafeForTime(480, 0.2);

            sleep(400);

// STEP 9: Original parking movement
            drive.driveForTime(1375, 0.5);

            sleep(750);

            drive.strafeForTime(650, -0.2);

            sleep(200);
            drive.stop();
        }
    }
}
