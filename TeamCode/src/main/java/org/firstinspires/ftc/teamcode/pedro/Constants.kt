/*package ro.gearmaniacs.teamcode.pedro

import com.pedropathing.control.FilteredPIDFCoefficients
import com.pedropathing.control.PIDFCoefficients
import com.pedropathing.follower.Follower
import com.pedropathing.follower.FollowerConstants
import com.pedropathing.ftc.FollowerBuilder
import com.pedropathing.ftc.drivetrains.MecanumConstants
import com.pedropathing.ftc.localization.Encoder
import com.pedropathing.ftc.localization.constants.PinpointConstants
import com.pedropathing.ftc.localization.constants.ThreeWheelConstants
import com.pedropathing.paths.PathConstraints
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.HardwareMap
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit
import org.firstinspires.ftc.teamcode.Constants.localizerConstants


object Constants {
    var followerConstants: FollowerConstants? = FollowerConstants()
        .mass(8.0)
        .forwardZeroPowerAcceleration(-52.61258550528765)
        .lateralZeroPowerAcceleration(-99.03841536301793)
        .useSecondaryTranslationalPIDF(false)
        .useSecondaryHeadingPIDF(false)
        .useSecondaryDrivePIDF(false)
        .centripetalScaling(0.0005)
        .translationalPIDFCoefficients(PIDFCoefficients(0.5, 0.0, 0.05, 0.0))
        .headingPIDFCoefficients(PIDFCoefficients(3.0, 0.0, 0.1, 0.0))
        .drivePIDFCoefficients(
            FilteredPIDFCoefficients(0.01, 0.0, 0.00001, 0.6, 0.0)
        )

    var driveConstants: MecanumConstants? = MecanumConstants()
        .leftFrontMotorName("lf")
        .leftRearMotorName("lr")
        .rightFrontMotorName("rf")
        .rightRearMotorName("rr")
        .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
        .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
        .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
        .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD)
        .xVelocity(63.81283798210565)
        .yVelocity(45.34621518320061)

    /*var localizerConstants: ThreeWheelConstants? = ThreeWheelConstants()
        .forwardTicksToInches(-0.0029751574529113)
        .strafeTicksToInches(0.002961654916281677)
        .turnTicksToInches(0.0031812761530491717)
        .leftPodY(7.48031)
        .rightPodY(-7.48031)
        .strafePodX(-6.29922126)
        .leftEncoder_HardwareMapName("leftFront")
        .rightEncoder_HardwareMapName("leftRear")
        .strafeEncoder_HardwareMapName("rightFront")
        .leftEncoderDirection(Encoder.REVERSE)
        .rightEncoderDirection(Encoder.FORWARD)
        .strafeEncoderDirection(Encoder.REVERSE)
        */


    var localizerConstants: PinpointConstants? = PinpointConstants()
        .forwardPodY(-5.0)
        .strafePodX(0.5)
        .distanceUnit(DistanceUnit.CM)
        .hardwareMapName("pinpoint")
        .encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
        .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
        .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)


    var pathConstraints: PathConstraints = PathConstraints(
        0.995,
        500.0,
        1.0,
        1.0
    )

    fun createFollower(hardwareMap: HardwareMap?): Follower? {
        return FollowerBuilder(followerConstants, hardwareMap)
            .mecanumDrivetrain(driveConstants)
            .pinpointLocalizer(localizerConstants)
            .pathConstraints(pathConstraints)
            .build()
        }
}

 */

/*
package ro.gearmaniacs.teamcode.pedro

import com.pedropathing.control.FilteredPIDFCoefficients
import com.pedropathing.control.PIDFCoefficients
import com.pedropathing.follower.Follower
import com.pedropathing.follower.FollowerConstants
import com.pedropathing.ftc.FollowerBuilder
import com.pedropathing.ftc.drivetrains.MecanumConstants
import com.pedropathing.ftc.localization.constants.PinpointConstants
import com.pedropathing.paths.PathConstraints
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.HardwareMap
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit


object Constants {

    val pathConstraints: PathConstraints = PathConstraints(
        0.99,
        100.0,
        1.2,
        1.0)
    val followerConstants: FollowerConstants = FollowerConstants()
        .mass(11.5)
        .forwardZeroPowerAcceleration(-22.35)
        .lateralZeroPowerAcceleration(-62.40)
        .useSecondaryTranslationalPIDF(false)
        .useSecondaryHeadingPIDF(false)
        .useSecondaryDrivePIDF(false)
        .centripetalScaling(0.0005)
        //.translationalPIDFCoefficients(PIDFCoefficients(0.15, 0.0, 0.016, 0.02))
        .translationalPIDFCoefficients(PIDFCoefficients(0.18, 0.0, 0.027, 0.02))
        //.headingPIDFCoefficients(PIDFCoefficients(2.0, 0.0, 0.09, 0.035))
        .headingPIDFCoefficients(PIDFCoefficients(1.8, 0.0, 0.12, 0.0035))
        //.drivePIDFCoefficients(FilteredPIDFCoefficients(0.05, 0.0, 0.00006, 0.6, 0.03))
        .drivePIDFCoefficients(FilteredPIDFCoefficients(0.05, 0.0, 0.00005, 0.6, 0.02))



    val driveConstants: MecanumConstants = MecanumConstants()
        .maxPower(1.0)
        .leftFrontMotorName("lf")
        .leftRearMotorName("lr")
        .rightFrontMotorName("rf")
        .rightRearMotorName("rr")
        .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
        .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
        .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
        .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD)
        .xVelocity(90.80)
        .yVelocity(70.60)
        .useBrakeModeInTeleOp(true)
        .useVoltageCompensation(true)



    val localizerConstants: PinpointConstants = PinpointConstants()
        .forwardPodY(-15.0)
        .strafePodX(1.55)
        .distanceUnit(DistanceUnit.CM)
        .hardwareMapName("pinpoint")
        .encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
        .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
        .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.REVERSED)


    fun createFollower(hardwareMap: HardwareMap): Follower {
        return FollowerBuilder(followerConstants, hardwareMap)
            .pathConstraints(pathConstraints)
            .pinpointLocalizer(localizerConstants)
            .mecanumDrivetrain(driveConstants)
            .build()
    }
}
*/

/*
package ro.gearmaniacs.teamcode.pedro

import com.bylazar.configurables.annotations.Configurable
import com.pedropathing.control.FilteredPIDFCoefficients
import com.pedropathing.control.PIDFCoefficients
import com.pedropathing.follower.Follower
import com.pedropathing.follower.FollowerConstants
import com.pedropathing.ftc.FollowerBuilder
import com.pedropathing.ftc.drivetrains.MecanumConstants
import com.pedropathing.ftc.localization.constants.PinpointConstants
import com.pedropathing.paths.PathConstraints
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.HardwareMap
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit


@Configurable
object Constants {

    val pathConstraints: PathConstraints = PathConstraints(
        0.99,
        80.0,
        1.4,
        1.0)

    var followerConstants: FollowerConstants = FollowerConstants()
        .mass(11.5)
        .forwardZeroPowerAcceleration(-22.35)
        .lateralZeroPowerAcceleration(-62.40)
        .useSecondaryTranslationalPIDF(false)
        .useSecondaryHeadingPIDF(false)
        .useSecondaryDrivePIDF(false)
        .centripetalScaling(0.0005)
        .translationalPIDFCoefficients(PIDFCoefficients(0.1, 0.0, 0.01, 0.015))
        .headingPIDFCoefficients(PIDFCoefficients(1.0, 0.0, 0.06, 0.0035))
        .drivePIDFCoefficients(FilteredPIDFCoefficients(0.025, 0.0, 0.00001, 0.6, 0.02))


    var driveConstants: MecanumConstants = MecanumConstants()
        .maxPower(1.0)
        .leftFrontMotorName("lf")
        .leftRearMotorName("lr")
        .rightFrontMotorName("rf")
        .rightRearMotorName("rr")
        .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
        .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
        .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
        .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD)
        .xVelocity(90.80)
        .yVelocity(70.60)
        .useBrakeModeInTeleOp(true)
        .useVoltageCompensation(true)



    var localizerConstants: PinpointConstants = PinpointConstants()
        .forwardPodY(-15.0)
        .strafePodX(1.55)
        .distanceUnit(DistanceUnit.CM)
        .hardwareMapName("pinpoint")
        .encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
        .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
        .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.REVERSED)


    fun createFollower(hardwareMap: HardwareMap): Follower {
        return FollowerBuilder(followerConstants, hardwareMap)
            .pathConstraints(pathConstraints)
            .pinpointLocalizer(localizerConstants)
            .mecanumDrivetrain(driveConstants)
            .build()
    }
}
*/

// File: TeamCode/src/main/java/ro/gearmaniacs/teamcode/pedro/Constants.kt
package org.firstinspires.ftc.teamcode.pedro

import com.bylazar.configurables.annotations.Configurable
import com.pedropathing.control.FilteredPIDFCoefficients
import com.pedropathing.control.PIDFCoefficients
import com.pedropathing.follower.Follower
import com.pedropathing.follower.FollowerConstants
import com.pedropathing.ftc.FollowerBuilder
import com.pedropathing.ftc.drivetrains.MecanumConstants
import com.pedropathing.ftc.localization.constants.PinpointConstants
import com.pedropathing.geometry.Pose
import com.pedropathing.paths.PathConstraints
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.HardwareMap
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D

@Configurable
object Constants {

    // ----------------- Path constraints -----------------
    var pathConstraints: PathConstraints = PathConstraints(
        0.99,   // maxVelScale
        100.0,   // maxAccel
        1.23,    // maxAngVel
        1.0     // maxAngAccel
    )

    // ----------------- Follower tuning -----------------
    var followerConstants: FollowerConstants = FollowerConstants()
        .mass(12.6)
        .forwardZeroPowerAcceleration(-27.41)
        .lateralZeroPowerAcceleration(-66.69)
        .useSecondaryTranslationalPIDF(false)
        .useSecondaryHeadingPIDF(false)
        .useSecondaryDrivePIDF(false)
        .centripetalScaling(0.0005)
        .translationalPIDFCoefficients(PIDFCoefficients(0.25, 0.0, 0.025, 0.01))
        .headingPIDFCoefficients(PIDFCoefficients(1.5, 0.0, 0.08, 0.0035))
        .drivePIDFCoefficients(FilteredPIDFCoefficients(0.025, 0.0, 0.00001, 0.6, 0.02))

    // ----------------- Drivetrain constants -----------------
    var driveConstants: MecanumConstants = MecanumConstants()
        .maxPower(1.0)
        .leftFrontMotorName("lf")
        .leftRearMotorName("lr")
        .rightFrontMotorName("rf")
        .rightRearMotorName("rr")
        .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
        .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
        .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
        .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD)
        .xVelocity(88.80)
        .yVelocity(71.10)
        .useBrakeModeInTeleOp(true)
        //.useVoltageCompensation(true)

    // ----------------- Pinpoint localizer constants -----------------
    var localizerConstants: PinpointConstants = PinpointConstants()
        .forwardPodY(-15.0)
        .strafePodX(1.55)
        .distanceUnit(DistanceUnit.CM) // Pedro pose units (your choice)
        .hardwareMapName("pinpoint")
        .encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
        .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
        .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.REVERSED)

    // ----------------- Pinpoint device handle -----------------
    // We grab this in createFollower so TeleOp can reset/sync the board.

    lateinit var pinpoint: GoBildaPinpointDriver
        private set

    /**
     * Build Pedro follower AND cache the pinpoint device for later resets.
     * IMPORTANT: hardwareMapName must match your configuration name ("pinpoint").
     */
    @JvmStatic
    fun createFollower(hardwareMap: HardwareMap): Follower {
        pinpoint = hardwareMap.get(GoBildaPinpointDriver::class.java, localizerConstants.hardwareMapName)

        return FollowerBuilder(followerConstants, hardwareMap)
            .pathConstraints(pathConstraints)
            .pinpointLocalizer(localizerConstants)
            .mecanumDrivetrain(driveConstants)
            .build()
    }

    /**
     * Call while robot is perfectly still (init is best).
     * Zeros position and resets IMU on the Pinpoint board.
     */
    @JvmStatic
    fun resetPinpointIMU() {
        if (::pinpoint.isInitialized) {
            pinpoint.recalibrateIMU()
        }
    }

    /**
     * Force Pinpoint's internal pose to match a Pedro Pose.
     *
     * NOTE ABOUT UNITS:
     * - Your Pedro pose is in CM because PinpointConstants.distanceUnit(CM).
     * - Many Pinpoint driver versions want position in MM.
     *   So we convert CM -> MM by * 10.0.
     *
     * If your driver version uses different units, change the conversion here.
     */
}
