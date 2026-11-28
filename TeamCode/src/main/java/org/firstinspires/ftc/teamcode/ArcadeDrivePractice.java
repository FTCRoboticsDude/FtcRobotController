package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.ArcadeDrive;

@TeleOp
public class ArcadeDrivePractice extends OpMode {
    ArcadeDrive drive = new ArcadeDrive();
    double throttle, spin;

    @Override
    public void init() {
        drive.init(hardwareMap);
        throttle = -gamepad1.left_stick_y;
        spin = gamepad1.left_stick_x;

    }

    @Override
    public void loop() {
        drive.drive(throttle, spin);

    }
}
