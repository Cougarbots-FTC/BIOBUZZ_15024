/*
package org.firstinspires.ftc.teamcode.opModes;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.MecanumDrive;
import org.firstinspires.ftc.teamcode.subsystems.MecanumDriveTest;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;

@Autonomous(name = "Buzz Auto")
public class buzzAuto extends LinearOpMode {

    private Servo intakeLatch;
    private MecanumDrive drive;

    @Override
    public void runOpMode() {

        // Initialize servo
        intakeLatch = hardwareMap.get(Servo.class, "intakeLatch");
        drive  = new MecanumDrive(this);
        // Initialize drive motors

        // Initial servo position

        // intakeLatch.setPosition(1.0);

        // Wait for driver to press START
        waitForStart();

        if (opModeIsActive()) {

            // Release intake latch
            intakeLatch.setPosition(1.0);


            // Allow latch to release
            sleep(500);

            // Drive forward slowly
            drive.driveForTime(425,.5);
            // Drive forward for a short distance of time
            sleep(750);

            // Stop the robot
            drive.stop();
        }
    }
}*/
package org.firstinspires.ftc.teamcode.opModes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.intakeLatch;
//import org.firstinspires.ftc.teamcode.subsystems.Paths;
@Autonomous(name = "Buzz Auto")
public class buzzAuto extends LinearOpMode {

    //private Paths paths;
    private intakeLatch intakeLatch;
    private Intake intake;
    private Outtake outtake;

    @Override
    public void runOpMode() {
        //paths = new Paths();
        intakeLatch = new intakeLatch(hardwareMap);
        intake = new Intake(this);
        outtake = new Outtake(this);

        outtake.resetKickAuto();
        outtake.shootOff();

        waitForStart();

        if (opModeIsActive()) {
            // Release latch
            intakeLatch.releaseLatch();
            sleep(500);

            // Paths
            //paths.path1();
            //paths.path2();
            //paths.path3();

            // Shoot
            outtake.shootOn(1525);
            sleep(2000);

            intake.deliveryOn(1.0);
            sleep(100);
            intake.deliveryOff();
            sleep(300);
            outtake.kickAuto();
            sleep(500);
            outtake.resetKickAuto();
            sleep(1500);

            intake.deliveryOn(1.0);
            sleep(400);
            intake.deliveryOff();
            sleep(300);
            outtake.kickAuto();
            sleep(500);
            outtake.resetKickAuto();
            sleep(1500);

            intake.deliveryOn(1.0);
            sleep(400);
            intake.deliveryOff();
            sleep(300);
            outtake.kickAuto();
            sleep(500);
            outtake.resetKickAuto();
            sleep(2000);

            outtake.shootOff();
            intake.deliveryOff();

            // Intake + remaining paths
            intake.intakeOn(1.0);
            /*
            paths.path4();
            paths.path5();
            intake.intakeOff();

            paths.path6();
            paths.path7();
            paths.path8();
            */

        }
    }
}
