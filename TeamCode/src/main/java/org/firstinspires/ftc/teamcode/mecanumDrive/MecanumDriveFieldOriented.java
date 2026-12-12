package org.firstinspires.ftc.teamcode.mecanumDrive;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

@TeleOp(name = "Mecanum Drive Dont Use", group = "Robot")
public class MecanumDriveFieldOriented extends OpMode {
    private DcMotor leftFrontMotor, rightFrontMotor, leftBackMotor, rightBackMotor;
    private IMU imu;

    @Override
    public void init() {
        leftFrontMotor = hardwareMap.get(DcMotor.class, "front_Left_motor");
        rightFrontMotor = hardwareMap.get(DcMotor.class, "front_Right_motor");
        leftBackMotor = hardwareMap.get(DcMotor.class, "back_Left_motor");
        rightBackMotor = hardwareMap.get(DcMotor.class, "back_Right_motor");

        leftFrontMotor.setDirection(DcMotor.Direction.REVERSE);
        leftBackMotor.setDirection(DcMotor.Direction.REVERSE);

        rightFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightBackMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftBackMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        imu = hardwareMap.get(IMU.class, "imu");

        RevHubOrientationOnRobot RevOrientaion = new RevHubOrientationOnRobot(RevHubOrientationOnRobot.LogoFacingDirection.UP, 
            RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
        imu.initialize(new IMU.Parameters(RevOrientaion));
    }

    @Override 
    public void loop() {
        double foward = -gamepad1.left_stick_y;
        double strafe = gamepad1.left_stick_x;
        double rotate = gamepad1.right_stick_x;
        if (gamepad1.a) {
            imu.resetYaw();
            telemetry.addData(
                "Yaw (degrees)",
                "%.1f",
                imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES)
);
        }
        if(gamepad1.b){
            telemetry.addData("in field oriented mode", "false");
            drive(foward, strafe, rotate);
        }
        else{
            telemetry.addData("in field oriented mode", "true");
            this.driveFieldRelative(foward, strafe, rotate, imu);
        }
        telemetry.update();
    }

    public void drive(double foward, double strafe, double rotate){
        double frontLeftPower = foward + strafe + rotate;
        double backLeftPower = foward - strafe + rotate;
        double frontRightPower = foward - strafe - rotate;
        double backRightPower = foward + strafe - rotate;

        double maxPower = 1.0;
        double maxSpeed = 1.0;

        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));
        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));

        leftFrontMotor.setPower(maxSpeed * (frontLeftPower / maxPower));
        leftBackMotor.setPower(maxSpeed * (backLeftPower / maxPower));
        rightFrontMotor.setPower(maxSpeed * (frontRightPower / maxPower));
        rightBackMotor.setPower(maxSpeed * (backRightPower / maxPower));
    }

    public void driveFieldRelative(double forward, double strafe, double rotate, IMU imu) {
    double yaw = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);

    double theta = Math.atan2(forward, strafe);
    double r = Math.hypot(strafe, forward);
    theta = AngleUnit.normalizeRadians(theta - yaw);

    double newForward = r * Math.sin(theta);
    double newStrafe = r * Math.cos(theta);

    drive(newForward, newStrafe, rotate);
}

}