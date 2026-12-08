package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Utility;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.eventloop.opmode.Utility;

@Utility(name="Test Each Motor")
public class testEachMoter extends LinearOpMode{
    DcMotorEx one, two, three, four;

    @Override
    public void runOpMode() throws InterruptedException{
        one = hardwareMap.get(DcMotorEx.class, "one");
        two = hardwareMap.get(DcMotorEx.class, "two");
        three = hardwareMap.get(DcMotorEx.class, "three");
        four = hardwareMap.get(DcMotorEx.class, "four");
        waitForStart();
        while(opModeIsActive()) {
            one.setPower(gamepad1.left_stick_x);
            two.setPower(gamepad1.left_stick_y);
            three.setPower(gamepad1.right_stick_x);
            four.setPower(gamepad1.right_stick_y);
        }
    }
}