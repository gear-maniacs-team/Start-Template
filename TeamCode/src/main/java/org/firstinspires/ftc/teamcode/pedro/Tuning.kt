//@file:Suppress("MemberVisibilityCanBePrivate", "unused")
//
//package org.firstinspires.ftc.teamcode.pedro
//
//import com.bylazar.configurables.PanelsConfigurables
//import com.bylazar.configurables.annotations.Configurable
//import com.bylazar.configurables.annotations.IgnoreConfigurable
//import com.bylazar.field.PanelsField
//import com.bylazar.field.Style
//import com.bylazar.telemetry.PanelsTelemetry
//import com.bylazar.telemetry.TelemetryManager
//import com.pedropathing.follower.Follower
//import com.pedropathing.geometry.BezierCurve
//import com.pedropathing.geometry.BezierLine
//import com.pedropathing.geometry.Pose
//import com.pedropathing.math.Vector
//import com.pedropathing.paths.HeadingInterpolator
//import com.pedropathing.paths.Path
//import com.pedropathing.paths.PathChain
//import com.pedropathing.telemetry.SelectScope
//import com.pedropathing.telemetry.SelectableOpMode
//import com.pedropathing.util.PoseHistory
//import com.qualcomm.robotcore.eventloop.opmode.OpMode
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp
//import java.util.function.Consumer
//import java.util.function.Supplier
//import kotlin.math.abs
//import kotlin.math.pow
//
///**
// * This is the Tuning class. It contains a selection menu for various tuning OpModes.
// *
// * @author Baron Henderson - 20077 The Indubitables
// * @version 1.0, 6/26/2025
// */
//@Configurable
//@TeleOp(name = "Tuning", group = "Pedro Pathing")
//class Tuning : SelectableOpMode(
//    "Select a Tuning OpMode",
//    Consumer { s: SelectScope<Supplier<OpMode?>> ->
//        s.folder("Localization") { l ->
//            l.add("Localization Test") { LocalizationTest() }
//            l.add("Forward Tuner") { ForwardTuner() }
//            l.add("Lateral Tuner") { LateralTuner() }
//            l.add("Turn Tuner") { TurnTuner() }
//        }
//        s.folder("Automatic") { a ->
//            a.add("Forward Velocity Tuner") { ForwardVelocityTuner() }
//            a.add("Lateral Velocity Tuner") { LateralVelocityTuner() }
//            a.add("Forward Zero Power Acceleration Tuner") { ForwardZeroPowerAccelerationTuner() }
//            a.add("Lateral Zero Power Acceleration Tuner") { LateralZeroPowerAccelerationTuner() }
//        }
//        s.folder("Manual") { p ->
//            p.add("Translational Tuner") { TranslationalTuner() }
//            p.add("Heading Tuner") { HeadingTuner() }
//            p.add("Drive Tuner") { DriveTuner() }
//            p.add("Line Tuner") { Line() }
//            p.add("Centripetal Tuner") { CentripetalTuner() }
//        }
//        s.folder("Tests") { p ->
//            p.add("Line") { Line() }
//            p.add("Triangle") { Triangle() }
//            p.add("Circle") { Circle() }
//        }
//    }
//) {
//
//    override fun onSelect() {
//        follower = Constants.createFollower(hardwareMap)
//        if (poseHistory == null) {
//            PanelsConfigurables.refreshClass(this)
//        }
//
//        follower!!.setStartingPose(Pose())
//
//        poseHistory = follower!!.poseHistory
//        telemetryM = PanelsTelemetry.telemetry
//
//        Drawing.init()
//    }
//
//    override fun onLog(lines: MutableList<String>?) {
//        // intentionally empty
//    }
//
//    companion object {
//        @JvmStatic var follower: Follower? = null
//
//        @IgnoreConfigurable @JvmStatic var poseHistory: PoseHistory? = null
//        @IgnoreConfigurable @JvmStatic var telemetryM: TelemetryManager? = null
//        @IgnoreConfigurable @JvmStatic val changes: ArrayList<String> = ArrayList()
//
//        @JvmStatic
//        fun drawOnlyCurrent() {
//            try {
//                Drawing.drawRobot(follower?.pose)
//                Drawing.sendPacket()
//            } catch (e: Exception) {
//                throw RuntimeException("Drawing failed $e")
//            }
//        }
//
//        @JvmStatic
//        fun draw() {
//            follower?.let { Drawing.drawDebug(it) }
//        }
//
//        /** This creates a full stop of the robot by setting the drive motors to run at 0 power. */
//        @JvmStatic
//        fun stopRobot() {
//            follower?.startTeleopDrive(true)
//            follower?.setTeleOpDrive(0.0, 0.0, 0.0, true)
//        }
//    }
//}
//
///**
// * LocalizationTest OpMode
// */
//class LocalizationTest : OpMode() {
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug(
//            "This will print your robot's position to telemetry while " +
//                    "allowing robot control through a basic mecanum drive on gamepad 1."
//        )
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        Tuning.follower!!.startTeleopDrive()
//        Tuning.follower!!.update()
//    }
//
//    override fun loop() {
//        Tuning.follower!!.setTeleOpDrive(
//            -gamepad1.left_stick_y.toDouble(),
//            -gamepad1.left_stick_x.toDouble(),
//            -gamepad1.right_stick_x.toDouble(),
//            true
//        )
//        Tuning.follower!!.update()
//
//        val pose = Tuning.follower!!.pose
//        Tuning.telemetryM!!.debug("x:${pose.x}")
//        Tuning.telemetryM!!.debug("y:${pose.y}")
//        Tuning.telemetryM!!.debug("heading:${pose.heading}")
//        Tuning.telemetryM!!.debug("total heading:${Tuning.follower!!.totalHeading}")
//        Tuning.telemetryM!!.update(telemetry)
//
//        Tuning.draw()
//    }
//}
//
///**
// * ForwardTuner OpMode
// */
//class ForwardTuner : OpMode() {
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug(
//            "Pull your robot forward $DISTANCE inches. Your forward ticks to inches will be shown on the telemetry."
//        )
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun loop() {
//        Tuning.follower!!.update()
//
//        val moved = (Tuning.follower!!.pose.x - 72.0)
//        val forwardMult = Tuning.follower!!.poseTracker.localizer.forwardMultiplier
//        val multiplier = DISTANCE / (moved / forwardMult)
//
//        Tuning.telemetryM!!.debug("Distance Moved: $moved")
//        Tuning.telemetryM!!.debug(
//            "The multiplier will display what your forward ticks to inches should be to scale your current distance to $DISTANCE inches."
//        )
//        Tuning.telemetryM!!.debug("Multiplier: $multiplier")
//        Tuning.telemetryM!!.update(telemetry)
//
//        Tuning.draw()
//    }
//
//    companion object {
//        @JvmField var DISTANCE = 48.0
//    }
//}
//
///**
// * LateralTuner OpMode
// */
//class LateralTuner : OpMode() {
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug(
//            "Pull your robot to the right $DISTANCE inches. Your strafe ticks to inches will be shown on the telemetry."
//        )
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun loop() {
//        Tuning.follower!!.update()
//
//        val moved = (Tuning.follower!!.pose.y - 72.0)
//        val lateralMult = Tuning.follower!!.poseTracker.localizer.lateralMultiplier
//        val multiplier = DISTANCE / (moved / lateralMult)
//
//        Tuning.telemetryM!!.debug("Distance Moved: $moved")
//        Tuning.telemetryM!!.debug(
//            "The multiplier will display what your strafe ticks to inches should be to scale your current distance to $DISTANCE inches."
//        )
//        Tuning.telemetryM!!.debug("Multiplier: $multiplier")
//        Tuning.telemetryM!!.update(telemetry)
//
//        Tuning.draw()
//    }
//
//    companion object {
//        @JvmField var DISTANCE = 48.0
//    }
//}
//
///**
// * TurnTuner OpMode
// */
//class TurnTuner : OpMode() {
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug(
//            "Turn your robot $ANGLE radians. Your turn ticks to inches will be shown on the telemetry."
//        )
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun loop() {
//        Tuning.follower!!.update()
//
//        val total = Tuning.follower!!.totalHeading
//        val turnMult = Tuning.follower!!.poseTracker.localizer.turningMultiplier
//        val multiplier = ANGLE / (total / turnMult)
//
//        Tuning.telemetryM!!.debug("Total Angle: $total")
//        Tuning.telemetryM!!.debug(
//            "The multiplier will display what your turn ticks to inches should be to scale your current angle to $ANGLE radians."
//        )
//        Tuning.telemetryM!!.debug("Multiplier: $multiplier")
//        Tuning.telemetryM!!.update(telemetry)
//
//        Tuning.draw()
//    }
//
//    companion object {
//        @JvmField var ANGLE = 2.0 * Math.PI
//    }
//}
//
///**
// * ForwardVelocityTuner OpMode
// */
//class ForwardVelocityTuner : OpMode() {
//    private val velocities = ArrayList<Double>()
//    private var end = false
//
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug("The robot will run at 1 power until it reaches $DISTANCE inches forward.")
//        Tuning.telemetryM!!.debug("Make sure you have enough room, since the robot has inertia after cutting power.")
//        Tuning.telemetryM!!.debug("After running the distance, the robot will cut power from the drivetrain and display the forward velocity.")
//        Tuning.telemetryM!!.debug("Press B on game pad 1 to stop.")
//        Tuning.telemetryM!!.debug("pose", Tuning.follower!!.pose)
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        velocities.clear()
//        repeat(RECORD_NUMBER) { velocities.add(0.0) }
//        Tuning.follower!!.startTeleopDrive(true)
//        Tuning.follower!!.update()
//        end = false
//    }
//
//    override fun loop() {
//        if (gamepad1.bWasPressed()) {
//            Tuning.stopRobot()
//            requestOpModeStop()
//        }
//
//        Tuning.follower!!.update()
//        Tuning.draw()
//
//        if (!end) {
//            if (abs(Tuning.follower!!.pose.x) > (DISTANCE + 72.0)) {
//                end = true
//                Tuning.stopRobot()
//            } else {
//                Tuning.follower!!.setTeleOpDrive(1.0, 0.0, 0.0, true)
//                // Java had two versions; this matches your original comment block:
//                val currentVelocity = abs(Tuning.follower!!.poseTracker.localizer.velocity.x)
//                velocities.add(currentVelocity)
//                velocities.removeAt(0)
//            }
//        } else {
//            Tuning.stopRobot()
//
//            val average = velocities.average()
//
//            Tuning.telemetryM!!.debug("Forward Velocity: $average")
//            Tuning.telemetryM!!.debug("\n")
//            Tuning.telemetryM!!.debug("Press A to set the Forward Velocity temporarily (while robot remains on).")
//
//            velocities.forEachIndexed { i, v -> telemetry.addData(i.toString(), v) }
//
//            Tuning.telemetryM!!.update(telemetry)
//            telemetry.update()
//
//            if (gamepad1.aWasPressed()) {
//                Tuning.follower!!.setXVelocity(average)
//                Tuning.changes.add("XMovement: $average")
//            }
//        }
//    }
//
//    companion object {
//        @JvmField var DISTANCE = 48.0
//        @JvmField var RECORD_NUMBER = 10
//    }
//}
//
///**
// * LateralVelocityTuner OpMode
// */
//class LateralVelocityTuner : OpMode() {
//    private val velocities = ArrayList<Double>()
//    private var end = false
//
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug("The robot will run at 1 power until it reaches $DISTANCE inches to the left.")
//        Tuning.telemetryM!!.debug("Make sure you have enough room, since the robot has inertia after cutting power.")
//        Tuning.telemetryM!!.debug("After running the distance, the robot will cut power from the drivetrain and display the strafe velocity.")
//        Tuning.telemetryM!!.debug("Press B on Gamepad 1 to stop.")
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        velocities.clear()
//        repeat(RECORD_NUMBER) { velocities.add(0.0) }
//        Tuning.follower!!.startTeleopDrive(true)
//        Tuning.follower!!.update()
//        end = false
//    }
//
//    override fun loop() {
//        if (gamepad1.bWasPressed()) {
//            Tuning.stopRobot()
//            requestOpModeStop()
//        }
//
//        Tuning.follower!!.update()
//        Tuning.draw()
//
//        if (!end) {
//            if (abs(Tuning.follower!!.pose.y) > (DISTANCE + 72.0)) {
//                end = true
//                Tuning.stopRobot()
//            } else {
//                Tuning.follower!!.setTeleOpDrive(0.0, 1.0, 0.0, true)
//                val currentVelocity = abs(Tuning.follower!!.velocity.dot(Vector(1.0, Math.PI / 2)))
//                velocities.add(currentVelocity)
//                velocities.removeAt(0)
//            }
//        } else {
//            Tuning.stopRobot()
//
//            val average = velocities.average()
//            Tuning.telemetryM!!.debug("Strafe Velocity: $average")
//            Tuning.telemetryM!!.debug("\n")
//            Tuning.telemetryM!!.debug("Press A to set the Lateral Velocity temporarily (while robot remains on).")
//            Tuning.telemetryM!!.update(telemetry)
//
//            if (gamepad1.aWasPressed()) {
//                Tuning.follower!!.setYVelocity(average)
//                Tuning.changes.add("YMovement: $average")
//            }
//        }
//    }
//
//    companion object {
//        @JvmField var DISTANCE = 48.0
//        @JvmField var RECORD_NUMBER = 10
//    }
//}
//
///**
// * ForwardZeroPowerAccelerationTuner OpMode
// */
//class ForwardZeroPowerAccelerationTuner : OpMode() {
//    private val accelerations = ArrayList<Double>()
//    private var previousVelocity = 0.0
//    private var previousTimeNano: Long = 0L
//    private var stopping = false
//    private var end = false
//
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug("The robot will run forward until it reaches $VELOCITY inches per second.")
//        Tuning.telemetryM!!.debug("Then, it will cut power from the drivetrain and roll to a stop.")
//        Tuning.telemetryM!!.debug("Make sure you have enough room.")
//        Tuning.telemetryM!!.debug("After stopping, the forward zero power acceleration (natural deceleration) will be displayed.")
//        Tuning.telemetryM!!.debug("Press B on Gamepad 1 to stop.")
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        Tuning.follower!!.startTeleopDrive(false)
//        Tuning.follower!!.update()
//        Tuning.follower!!.setTeleOpDrive(1.0, 0.0, 0.0, true)
//        stopping = false
//        end = false
//        accelerations.clear()
//    }
//
//    override fun loop() {
//        if (gamepad1.bWasPressed()) {
//            Tuning.stopRobot()
//            requestOpModeStop()
//        }
//
//        Tuning.follower!!.update()
//        Tuning.draw()
//
//        val heading = Vector(1.0, Tuning.follower!!.pose.heading)
//
//        if (!end) {
//            if (!stopping) {
//                val v = Tuning.follower!!.velocity.dot(heading)
//                if (v > VELOCITY) {
//                    previousVelocity = v
//                    previousTimeNano = System.nanoTime()
//                    stopping = true
//                    Tuning.follower!!.setTeleOpDrive(0.0, 0.0, 0.0, true)
//                }
//            } else {
//                val currentVelocity = Tuning.follower!!.velocity.dot(heading)
//                val dt = (System.nanoTime() - previousTimeNano) / 10.0.pow(9.0)
//                accelerations.add((currentVelocity - previousVelocity) / dt)
//                previousVelocity = currentVelocity
//                previousTimeNano = System.nanoTime()
//
//                if (currentVelocity < Tuning.follower!!.constraints.velocityConstraint) {
//                    end = true
//                }
//            }
//        } else {
//            val average = if (accelerations.isEmpty()) 0.0 else accelerations.average()
//
//            Tuning.telemetryM!!.debug("Forward Zero Power Acceleration (Deceleration): $average")
//            Tuning.telemetryM!!.debug("\n")
//            Tuning.telemetryM!!.debug("Press A to set the Forward Zero Power Acceleration temporarily (while robot remains on).")
//            Tuning.telemetryM!!.update(telemetry)
//
//            if (gamepad1.aWasPressed()) {
//                Tuning.follower!!.constants.forwardZeroPowerAcceleration = average
//                Tuning.changes.add("Forward Zero Power Acceleration: $average")
//            }
//        }
//    }
//
//    companion object {
//        @JvmField var VELOCITY = 30.0
//    }
//}
//
///**
// * LateralZeroPowerAccelerationTuner OpMode
// */
//class LateralZeroPowerAccelerationTuner : OpMode() {
//    private val accelerations = ArrayList<Double>()
//    private var previousVelocity = 0.0
//    private var previousTimeNano: Long = 0L
//    private var stopping = false
//    private var end = false
//
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug("The robot will run to the left until it reaches $VELOCITY inches per second.")
//        Tuning.telemetryM!!.debug("Then, it will cut power from the drivetrain and roll to a stop.")
//        Tuning.telemetryM!!.debug("Make sure you have enough room.")
//        Tuning.telemetryM!!.debug("After stopping, the lateral zero power acceleration (natural deceleration) will be displayed.")
//        Tuning.telemetryM!!.debug("Press B on game pad 1 to stop.")
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        Tuning.follower!!.startTeleopDrive(false)
//        Tuning.follower!!.update()
//        Tuning.follower!!.setTeleOpDrive(0.0, 1.0, 0.0, true)
//        stopping = false
//        end = false
//        accelerations.clear()
//    }
//
//    override fun loop() {
//        if (gamepad1.bWasPressed()) {
//            Tuning.stopRobot()
//            requestOpModeStop()
//        }
//
//        Tuning.follower!!.update()
//        Tuning.draw()
//
//        val heading = Vector(1.0, Tuning.follower!!.pose.heading - Math.PI / 2.0)
//
//        if (!end) {
//            if (!stopping) {
//                val v = abs(Tuning.follower!!.velocity.dot(heading))
//                if (v > VELOCITY) {
//                    previousVelocity = v
//                    previousTimeNano = System.nanoTime()
//                    stopping = true
//                    Tuning.follower!!.setTeleOpDrive(0.0, 0.0, 0.0, true)
//                }
//            } else {
//                val currentVelocity = abs(Tuning.follower!!.velocity.dot(heading))
//                val dt = (System.nanoTime() - previousTimeNano) / 10.0.pow(9.0)
//                accelerations.add((currentVelocity - previousVelocity) / dt)
//                previousVelocity = currentVelocity
//                previousTimeNano = System.nanoTime()
//
//                if (currentVelocity < Tuning.follower!!.constraints.velocityConstraint) {
//                    end = true
//                }
//            }
//        } else {
//            val average = if (accelerations.isEmpty()) 0.0 else accelerations.average()
//
//            Tuning.telemetryM!!.debug("Lateral Zero Power Acceleration (Deceleration): $average")
//            Tuning.telemetryM!!.debug("\n")
//            Tuning.telemetryM!!.debug("Press A to set the Lateral Zero Power Acceleration temporarily (while robot remains on).")
//            Tuning.telemetryM!!.update(telemetry)
//
//            if (gamepad1.aWasPressed()) {
//                Tuning.follower!!.constants.lateralZeroPowerAcceleration = average
//                Tuning.changes.add("Lateral Zero Power Acceleration: $average")
//            }
//        }
//    }
//
//    companion object {
//        @JvmField var VELOCITY = 30.0
//    }
//}
//
///**
// * TranslationalTuner OpMode
// */
//class TranslationalTuner : OpMode() {
//    private var forward = true
//    private var forwards: Path? = null
//    private var backwards: Path? = null
//
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug("This will activate the translational PIDF(s)")
//        Tuning.telemetryM!!.debug("The robot will try to stay in place while you push it laterally.")
//        Tuning.telemetryM!!.debug("You can adjust the PIDF values to tune the robot's translational PIDF(s).")
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        Tuning.follower!!.deactivateAllPIDFs()
//        Tuning.follower!!.activateTranslational()
//
//        forwards = Path(BezierLine(Pose(72.0, 72.0), Pose(DISTANCE + 72.0, 72.0))).apply {
//            setConstantHeadingInterpolation(0.0)
//        }
//        backwards = Path(BezierLine(Pose(DISTANCE + 72.0, 72.0), Pose(72.0, 72.0))).apply {
//            setConstantHeadingInterpolation(0.0)
//        }
//
//        Tuning.follower!!.followPath(forwards)
//    }
//
//    override fun loop() {
//        Tuning.follower!!.update()
//        Tuning.draw()
//
//        if (!Tuning.follower!!.isBusy) {
//            if (forward) {
//                forward = false
//                Tuning.follower!!.followPath(backwards)
//            } else {
//                forward = true
//                Tuning.follower!!.followPath(forwards)
//            }
//        }
//
//        Tuning.telemetryM!!.debug("Push the robot laterally to test the Translational PIDF(s).")
//        Tuning.telemetryM!!.addData("Zero Line", 0)
//        Tuning.telemetryM!!.addData("Error X", Tuning.follower!!.errorCalculator.translationalError.xComponent)
//        Tuning.telemetryM!!.addData("Error Y", Tuning.follower!!.errorCalculator.translationalError.yComponent)
//        Tuning.telemetryM!!.update(telemetry)
//    }
//
//    companion object {
//        @JvmField var DISTANCE = 40.0
//    }
//}
//
///**
// * HeadingTuner OpMode
// */
//class HeadingTuner : OpMode() {
//    private var forward = true
//    private var forwards: Path? = null
//    private var backwards: Path? = null
//
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug("This will activate the heading PIDF(s).")
//        Tuning.telemetryM!!.debug("The robot will try to stay at a constant heading while you try to turn it.")
//        Tuning.telemetryM!!.debug("You can adjust the PIDF values to tune the robot's heading PIDF(s).")
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        Tuning.follower!!.deactivateAllPIDFs()
//        Tuning.follower!!.activateHeading()
//
//        forwards = Path(BezierLine(Pose(72.0, 72.0), Pose(DISTANCE + 72.0, 72.0))).apply {
//            setConstantHeadingInterpolation(0.0)
//        }
//        backwards = Path(BezierLine(Pose(DISTANCE + 72.0, 72.0), Pose(72.0, 72.0))).apply {
//            setConstantHeadingInterpolation(0.0)
//        }
//
//        Tuning.follower!!.followPath(forwards)
//    }
//
//    override fun loop() {
//        Tuning.follower!!.update()
//        Tuning.draw()
//
//        if (!Tuning.follower!!.isBusy) {
//            if (forward) {
//                forward = false
//                Tuning.follower!!.followPath(backwards)
//            } else {
//                forward = true
//                Tuning.follower!!.followPath(forwards)
//            }
//        }
//
//        Tuning.telemetryM!!.debug("Turn the robot manually to test the Heading PIDF(s).")
//        Tuning.telemetryM!!.addData("Zero Line", 0)
//        Tuning.telemetryM!!.addData("Error", Tuning.follower!!.errorCalculator.headingError)
//        Tuning.telemetryM!!.update(telemetry)
//    }
//
//    companion object {
//        @JvmField var DISTANCE = 40.0
//    }
//}
//
///**
// * DriveTuner OpMode
// */
//class DriveTuner : OpMode() {
//    private var forward = true
//    private var forwards: PathChain? = null
//    private var backwards: PathChain? = null
//
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug("This will run the robot in a straight line going $DISTANCE inches forward.")
//        Tuning.telemetryM!!.debug("The robot will go forward and backward continuously along the path.")
//        Tuning.telemetryM!!.debug("Make sure you have enough room.")
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        Tuning.follower!!.deactivateAllPIDFs()
//        Tuning.follower!!.activateDrive()
//
//        forwards = Tuning.follower!!.pathBuilder()
//            .setGlobalDeceleration()
//            .addPath(BezierLine(Pose(72.0, 72.0), Pose(DISTANCE + 72.0, 72.0)))
//            .setConstantHeadingInterpolation(0.0)
//            .build()
//
//        backwards = Tuning.follower!!.pathBuilder()
//            .setGlobalDeceleration()
//            .addPath(BezierLine(Pose(DISTANCE + 72.0, 72.0), Pose(72.0, 72.0)))
//            .setConstantHeadingInterpolation(0.0)
//            .build()
//
//        Tuning.follower!!.followPath(forwards)
//    }
//
//    override fun loop() {
//        Tuning.follower!!.update()
//        Tuning.draw()
//
//        if (!Tuning.follower!!.isBusy) {
//            if (forward) {
//                forward = false
//                Tuning.follower!!.followPath(backwards)
//            } else {
//                forward = true
//                Tuning.follower!!.followPath(forwards)
//            }
//        }
//
//        Tuning.telemetryM!!.debug("Driving forward?: $forward")
//        Tuning.telemetryM!!.addData("Zero Line", 0)
//        Tuning.telemetryM!!.addData("Error", Tuning.follower!!.errorCalculator.driveErrors[1])
//        Tuning.telemetryM!!.update(telemetry)
//    }
//
//    companion object {
//        @JvmField var DISTANCE = 40.0
//    }
//}
//
///**
// * Line Test OpMode
// */
//class Line : OpMode() {
//    private var forward = true
//    private var forwards: Path? = null
//    private var backwards: Path? = null
//
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug("This will activate all the PIDF(s)")
//        Tuning.telemetryM!!.debug("The robot will go forward and backward continuously along the path while correcting.")
//        Tuning.telemetryM!!.debug("You can adjust the PIDF values to tune the robot's drive PIDF(s).")
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        Tuning.follower!!.activateAllPIDFs()
//
//        forwards = Path(BezierLine(Pose(72.0, 72.0), Pose(DISTANCE + 72.0, 72.0))).apply {
//            setConstantHeadingInterpolation(0.0)
//        }
//        backwards = Path(BezierLine(Pose(DISTANCE + 72.0, 72.0), Pose(72.0, 72.0))).apply {
//            setConstantHeadingInterpolation(0.0)
//        }
//
//        Tuning.follower!!.followPath(forwards)
//    }
//
//    override fun loop() {
//        Tuning.follower!!.update()
//        Tuning.draw()
//
//        if (!Tuning.follower!!.isBusy) {
//            if (forward) {
//                forward = false
//                Tuning.follower!!.followPath(backwards)
//            } else {
//                forward = true
//                Tuning.follower!!.followPath(forwards)
//            }
//        }
//
//        Tuning.telemetryM!!.debug("Driving Forward?: $forward")
//        Tuning.telemetryM!!.update(telemetry)
//    }
//
//    companion object {
//        @JvmField var DISTANCE = 40.0
//    }
//}
//
///**
// * CentripetalTuner OpMode
// */
//class CentripetalTuner : OpMode() {
//    private var forward = true
//    private var forwards: Path? = null
//    private var backwards: Path? = null
//
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug(
//            "This will run the robot in a curve going $DISTANCE inches to the left and the same number of inches forward."
//        )
//        Tuning.telemetryM!!.debug("The robot will go continuously along the path.")
//        Tuning.telemetryM!!.debug("Make sure you have enough room.")
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        Tuning.follower!!.activateAllPIDFs()
//
//        forwards = Path(
//            BezierCurve(
//                Pose(72.0, 72.0),
//                Pose(abs(DISTANCE) + 72.0, 72.0),
//                Pose(abs(DISTANCE) + 72.0, DISTANCE + 72.0)
//            )
//        )
//        backwards = Path(
//            BezierCurve(
//                Pose(abs(DISTANCE) + 72.0, DISTANCE + 72.0),
//                Pose(abs(DISTANCE) + 72.0, 72.0),
//                Pose(72.0, 72.0)
//            )
//        ).apply {
//            setTangentHeadingInterpolation()
//            reverseHeadingInterpolation()
//        }
//
//        Tuning.follower!!.followPath(forwards)
//    }
//
//    override fun loop() {
//        Tuning.follower!!.update()
//        Tuning.draw()
//
//        if (!Tuning.follower!!.isBusy) {
//            if (forward) {
//                forward = false
//                Tuning.follower!!.followPath(backwards)
//            } else {
//                forward = true
//                Tuning.follower!!.followPath(forwards)
//            }
//        }
//
//        Tuning.telemetryM!!.debug("Driving away from the origin along the curve?: $forward")
//        Tuning.telemetryM!!.update(telemetry)
//    }
//
//    companion object {
//        @JvmField var DISTANCE = 20.0
//    }
//}
//
///**
// * Triangle autonomous OpMode
// */
//class Triangle : OpMode() {
//    private val startPose = Pose(72.0, 72.0, Math.toRadians(0.0))
//    private val interPose = Pose(24.0 + 72.0, -24.0 + 72.0, Math.toRadians(90.0))
//    private val endPose = Pose(24.0 + 72.0, 24.0 + 72.0, Math.toRadians(45.0))
//
//    private var triangle: PathChain? = null
//
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug("This will run in a roughly triangular shape, starting on the bottom-middle point.")
//        Tuning.telemetryM!!.debug("So, make sure you have enough space to the left, front, and right to run the OpMode.")
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        Tuning.follower!!.setStartingPose(startPose)
//
//        triangle = Tuning.follower!!.pathBuilder()
//            .addPath(BezierLine(startPose, interPose))
//            .setLinearHeadingInterpolation(startPose.heading, interPose.heading)
//            .addPath(BezierLine(interPose, endPose))
//            .setLinearHeadingInterpolation(interPose.heading, endPose.heading)
//            .addPath(BezierLine(endPose, startPose))
//            .setLinearHeadingInterpolation(endPose.heading, startPose.heading)
//            .build()
//
//        Tuning.follower!!.followPath(triangle)
//    }
//
//    override fun loop() {
//        Tuning.follower!!.update()
//        Tuning.draw()
//
//        if (Tuning.follower!!.atParametricEnd()) {
//            Tuning.follower!!.followPath(triangle, true)
//        }
//    }
//}
//
///**
// * Circle autonomous OpMode
// */
//class Circle : OpMode() {
//    private var circle: PathChain? = null
//
//    override fun init() {
//        Tuning.follower!!.setStartingPose(Pose(72.0, 72.0))
//    }
//
//    override fun init_loop() {
//        Tuning.telemetryM!!.debug("This will run in a roughly circular shape of radius $RADIUS, starting on the right-most edge.")
//        Tuning.telemetryM!!.debug("So, make sure you have enough space to the left, front, and back to run the OpMode.")
//        Tuning.telemetryM!!.debug("It will also continuously face the center of the circle to test your heading and centripetal correction.")
//        Tuning.telemetryM!!.update(telemetry)
//        Tuning.follower!!.update()
//        Tuning.drawOnlyCurrent()
//    }
//
//    override fun start() {
//        circle = Tuning.follower!!.pathBuilder()
//            .addPath(
//                BezierCurve(
//                    Pose(72.0, 72.0),
//                    Pose(RADIUS + 72.0, 72.0),
//                    Pose(RADIUS + 72.0, RADIUS + 72.0)
//                )
//            )
//            .setHeadingInterpolation(HeadingInterpolator.facingPoint(72.0, RADIUS + 72.0))
//            .addPath(
//                BezierCurve(
//                    Pose(RADIUS + 72.0, RADIUS + 72.0),
//                    Pose(RADIUS + 72.0, (2.0 * RADIUS) + 72.0),
//                    Pose(72.0, (2.0 * RADIUS) + 72.0)
//                )
//            )
//            .setHeadingInterpolation(HeadingInterpolator.facingPoint(72.0, RADIUS + 72.0))
//            .addPath(
//                BezierCurve(
//                    Pose(72.0, (2.0 * RADIUS) + 72.0),
//                    Pose(-RADIUS + 72.0, (2.0 * RADIUS) + 72.0),
//                    Pose(-RADIUS + 72.0, RADIUS + 72.0)
//                )
//            )
//            .setHeadingInterpolation(HeadingInterpolator.facingPoint(72.0, RADIUS + 72.0))
//            .addPath(
//                BezierCurve(
//                    Pose(-RADIUS + 72.0, RADIUS + 72.0),
//                    Pose(-RADIUS + 72.0, 72.0),
//                    Pose(72.0, 72.0)
//                )
//            )
//            .setHeadingInterpolation(HeadingInterpolator.facingPoint(72.0, RADIUS + 72.0))
//            .build()
//
//        Tuning.follower!!.followPath(circle)
//    }
//
//    override fun loop() {
//        Tuning.follower!!.update()
//        Tuning.draw()
//
//        if (Tuning.follower!!.atParametricEnd()) {
//            Tuning.follower!!.followPath(circle)
//        }
//    }
//
//    companion object {
//        @JvmField var RADIUS = 10.0
//    }
//}
//
///**
// * Drawing helper for Panels
// */
//object Drawing {
//    const val ROBOT_RADIUS = 9.0
//    private val panelsField = PanelsField.field
//
//    private val robotLook = Style("", "#3F51B5", 0.75)
//    private val historyLook = Style("", "#4CAF50", 0.75)
//
//    fun init() {
//        panelsField.setOffsets(PanelsField.presets.PEDRO_PATHING)
//    }
//
//    fun drawDebug(follower: Follower) {
//        follower.currentPath?.let { path ->
//            drawPath(path, robotLook)
//
//            val t = path.closestPointTValue
//            val closestPoint = follower.getPointFromPath(t)
//            val headingGoal = path.getHeadingGoal(t)
//
//            drawRobot(Pose(closestPoint.x, closestPoint.y, headingGoal), robotLook)
//        }
//
//        drawPoseHistory(follower.poseHistory, historyLook)
//        drawRobot(follower.pose, historyLook)
//
//        sendPacket()
//    }
//
//    @JvmOverloads
//    fun drawRobot(pose: Pose?, style: Style = robotLook) {
//        if (pose == null) return
//        if (pose.x.isNaN() || pose.y.isNaN() || pose.heading.isNaN()) return
//
//        panelsField.setStyle(style)
//        panelsField.moveCursor(pose.x, pose.y)
//        panelsField.circle(ROBOT_RADIUS)
//
//        val v = pose.headingAsUnitVector
//        v.magnitude = v.magnitude * ROBOT_RADIUS
//        val x1 = pose.x + v.xComponent / 2.0
//        val y1 = pose.y + v.yComponent / 2.0
//        val x2 = pose.x + v.xComponent
//        val y2 = pose.y + v.yComponent
//
//        panelsField.setStyle(style)
//        panelsField.moveCursor(x1, y1)
//        panelsField.line(x2, y2)
//    }
//
//    fun drawPath(path: Path, style: Style) {
//        val points = path.panelsDrawingPoints
//
//        // sanitize NaNs
//        for (i in points[0].indices) {
//            for (j in points.indices) {
//                if (points[j][i].isNaN()) points[j][i] = 0.0
//            }
//        }
//
//        panelsField.setStyle(style)
//        panelsField.moveCursor(points[0][0], points[0][1])
//        panelsField.line(points[1][0], points[1][1])
//    }
//
//    fun drawPath(pathChain: PathChain, style: Style) {
//        for (i in 0 until pathChain.size()) {
//            drawPath(pathChain.getPath(i), style)
//        }
//    }
//
//    @JvmOverloads
//    fun drawPoseHistory(poseTracker: PoseHistory, style: Style = historyLook) {
//        panelsField.setStyle(style)
//
//        val xs = poseTracker.xPositionsArray
//        val ys = poseTracker.yPositionsArray
//        for (i in 0 until xs.size - 1) {
//            panelsField.moveCursor(xs[i], ys[i])
//            panelsField.line(xs[i + 1], ys[i + 1])
//        }
//    }
//
//    fun sendPacket() {
//        panelsField.update()
//    }
//}