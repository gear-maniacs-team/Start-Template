# FTC Kotlin Programming for Beginners

## Table of Contents
1. [Why Kotlin?](#why-kotlin)
2. [FTC SDK](#ftc-sdk)
3. [RobotManager](#robotmanager)
4. [Drivebase](#drivebase)
   1. [Kinematics](#kinematics)
   2. [The DriveBase class](#the-drivebase-class)
   3. [DriveBase implementation in TeleOp](#drivebase-implementation-in-teleop)
5. [Odometry](#odometry)
6. [PurePursuit](#purepursuit)
   1. [What is PurePursuit?](#what-is-purepursuit)
   2. [How to use it?](#how-to-actually-use-it)
7. [Key Observations This Season](#key-observations)


## Why Kotlin?

* [Kotlin in 100s](https://www.youtube.com/watch?v=xT8oP0wy-A0)

* [Video by Răzvan](https://youtu.be/BeHR_OFDGhI?t=158)

## FTC SDK

* [First Programming resources](https://www.firstinspires.org/resource-library/ftc/technology-information-and-resources)

* [Game Manual 0](https://gm0.org/en/latest/docs/software/index.html)

# Now that you have the basics, it's time to understand the more important stuff  :)    

## RobotManager

* What this does is basically allow us to no longer have to initialize the motors, servos and sensors, by doing it for us:

```kotlin
/**
 * This an example of how to implement an [RobotComponent] that has its lifecycle Managed by [RobotManager]
 * and have it injected into an OpMode
 *
 * The first thing we need to do is to have an @Inject constructor, so that Dagger can instantiate our class.
 * We also need to annotate the class with [OpModeScope] to ensure that only one instance of this Component
 * is created.
 */
@OpModeScope
class RobotComponentExample @Inject constructor() : RobotComponent() {

    /// Everything defined from here on out is optional,
    /// you do not need to define any of these properties or functions if you do not need them

    // Here you may define hardware devices that you may want to use in the component
    private val myMotor: DcMotor by hardwareDevice("my_motor_name")
    
    override fun init(hardwareMap: HardwareMap) {
        // Here you can further configure your hardware devices
        // For example:
        myMotor.direction = DcMotorSimple.Direction.FORWARD
    }
    
    override fun start() {
        // This is called right before the OpMode is started
        // This can be useful when working with motor Encoders for example
        // and you want to make sure that the encoder count is 0 before it start's moving
        myMotor.mode = DcMotor.RunMode.STOP_AND_RESET_ENCODER
    }
   
   fun runMotor(power : Int){
       myMotor.power = power
   }
}
```

* In doing so we can simply call the class in our OpMode like this:
```kotlin
@TeleOp
class ExampleOpmode : OpMode(){
    
    // We define the class/classes that we just created
    @Inject
    lateinit var rce: RobotComponentExample
    
    //Lastly, we inject the component
    init {
        getInjector().inject(this)
    }
    
    
    // Rest of your code goes here
    override fun init(){
        
    }
    
    override fun loop(){
        
    }
}
```

* [Class](https://github.com/gear-maniacs-team/Centerstage/blob/main/TeamCode/src/main/java/ro/gearmaniacs/teamcode/arch/RobotManager.kt)

## Drivebase

### Kinematics

* The Mecanum drivertrain can move in any direction while also being able to change its heading while doing so.

* This is better explained [here](https://research.ijcaonline.org/volume113/number3/pxc3901586.pdf) (This document is legendary and not hard to read if you know linear algebra
. It's basically mecanum-based odometry)

* [Code Implementation](https://github.com/gear-maniacs-team/Centerstage/blob/main/TeamCode/src/main/java/ro/gearmaniacs/teamcode/kinematics/MecanumKinematics.kt)

### The DriveBase class

* It is important to set the names of our motors in the drivebase file, as well as some important distances 
```kotlin
@OpModeScope
class DriveBase @Inject constructor() : RobotComponent() {

    val leftFront: DcMotorEx by hardwareDevice("left_front")
    val leftRear: DcMotorEx by hardwareDevice("left_rear")
    val rightFront: DcMotorEx by hardwareDevice("right_front")
    val rightRear: DcMotorEx by hardwareDevice("right_rear")

    private val all by lazy { listOf(leftFront, leftRear, rightRear, rightFront) }

    override fun init(hardwareMap: HardwareMap) {
        /// MAKE SURE that the wheels are moving forwards when setting power = 1.0
        leftFront.direction = DcMotorSimple.Direction.REVERSE
        leftRear.direction = DcMotorSimple.Direction.REVERSE
        rightFront.direction = DcMotorSimple.Direction.FORWARD
        rightRear.direction = DcMotorSimple.Direction.FORWARD


        setZeroPowerBehaviorAll(DcMotor.ZeroPowerBehavior.BRAKE)

        // Disable Encoders since we don't have wheel encoders
        setModeAll(DcMotor.RunMode.RUN_WITHOUT_ENCODER)
    }
   // Line 90 in DriveBase.kt
   companion object {
      const val WHEEL_RADIUS = 9.6 / 2.0 // Distance between wheel center and rollers
      const val DISTANCE_BETWEEN_FRONT_WHEELS = 40.5 // center to center
      const val DISTANCE_BETWEEN_LATERAL_WHEELS = 33.6 // center to center
      const val ROBOT_MAX_SPEED = 170.0 // in cm/s
      const val MAX_WHEEL_SPEED = ROBOT_MAX_SPEED / WHEEL_RADIUS // has to be in rad/s
   }
}
```

* [DriveBase class](https://github.com/gear-maniacs-team/Centerstage/blob/main/TeamCode/src/main/java/ro/gearmaniacs/teamcode/components/hardware/DriveBase.kt)

### Drivebase implementation in TeleOp

* An example of we control our DriveBase :
```kotlin
@TeleOp
class ExampleTeleOp : OpMode() {
   
   // We inject the drivebase class
    @Inject
    lateinit var driveBase: DriveBase

   init {
      getInjector().inject(this)
   }
    
    override fun init(){
    
}
   override fun loop(){
      // Call the movement function in loop
       movement()
   }
   // Create the movement function
   private fun movement(): WheelsSpeed {
      val x = gamepad1.right_stick_x.toDouble().expo(1.0)
      val y = -gamepad1.left_stick_y.toDouble().expo(1.0)
      val rotation = gamepad1.right_stick_y.toDouble().expo(1.0).rad

      val twist = 
         RobotTwist(x, y, rotation)
      

      val speed = MecanumKinematics.holonomicPowerInverseKinematics(twist)
      // Add a toggle for precision and turbo mode
      val multiplier = when {
         gamepad1.right_bumper -> 0.4 // Precision Mode
         gamepad1.left_bumper -> 1.0 //Turbo Mode
         else -> 0.75
      }

      return speed * multiplier
   }
}
```

## Odometry

* [The Clueless' video on Odometry](https://www.youtube.com/watch?v=ixsxDn_ddLE&t=1s)

* [Why Odometry?](https://www.youtube.com/watch?v=z-PK8VORw8U)

* [Odometry implementation](https://github.com/gear-maniacs-team/Centerstage/blob/main/TeamCode/src/main/java/ro/gearmaniacs/teamcode/components/sensors/EncodersComponent.kt)

## PurePursuit

### What is PurePursuit?
* Pure pursuit is a tracking algorithm that works by calculating the curvature that will move a vehicle
from its current position to some goal position. The whole point of the algorithm is to choose a goal
position that is some distance ahead of the vehicle on the path. The name pure pursuit comes from
the analogy that we use to describe the method. We tend to think of the vehicle as chasing a point
on the path some distance ahead of it - it is pursuing that moving point. That analogy is often used
to compare this method to the way humans drive. We tend to look some distance in front of the car
and head toward that spot. This lookahead distance changes as we drive to reflect the twist of the
road and vision occlusions.

* You can also find more good examples and more details [here](https://github.com/gear-maniacs-team/Centerstage/blob/main/TeamCode/src/main/java/ro/gearmaniacs/teamcode/pursuit/PurePursuit.kt)

### How to actually use it?

* First of all we create a LinearOpMode class:
```kotlin
@Autonomous
class ExampleAutonomous : LinearOpMode(){

    //We define the PurePursuit class
    private lateinit var purePursuit: PurePursuit
    
   // Also define your drivebase and the encoders
   @Inject
   lateinit var encoder: EncodersComponent

   @Inject
   lateinit var driveBase: DriveBase
   
   
   // Declare our path as a component
   @Inject
   private lateinit var examplePath: ExamplePath

   // Inject everything
   init {
      getInjector().inject(this)
   }
   
    override fun runOpMode(){
      
      // We can configure the initial position like this
       val initialRobotLocation = Point(0.0, 0.0)

       // Set the retrace policy 
        purePursuit.setRetracePolicy(PurePursuit.RetracePolicy.LAST_KNOWN_INTERSECTION)
       
       // Set the initial position
       // Note: The angle which the robot is facing is allways calculated on the Unic Circle (also cerc trigonometric)
       // We use the anglewrap function which makes the angle of -1 deg equal to 359 deg
       // Don t forget to convert to radians
        encoder.setPosition(RobotPos(initialRobotLocation, 90.deg.toRad()))

       val path = examplePath
       
        // start the algorithm and make sure it runs until the last waypoint
       purePursuit = PurePursuit(initialRobotLocation, path)
       while (!purePursuit.isFinished() && opModeIsActive()) {
          val pos = encoder.getPosition()
          val speed = purePursuit.followPath(pos).mapToPower() * 2.0
          driveBase.setPowerAll(speed)
          telemetry.addData("Speed", speed)
          telemetry.update()
       }
    }
}
```

* Afterwards we create the path class:
```kotlin
@OpModeScope
class ExamplePath @Inject constructor(
   // We can define components that we want to use here:
    rce : RobotComponentExample
) : PursuitPath (
   // The Robot will face the same direction while moving towards this point
   SimpleWaypoint(
      point=Point(x=60.0, y=60.0),
      // The bigger the follow and trigger radius, the faster the robot will be
      // Note that this will affect performance
      followRadius=10.0,
      triggerRadius= 10.0
   ).action(1000.milliseconds){
        // Action will happen with a delay of 1 second 
        // =(1000 milliseconds) before the robot moves forward
        rce.runMotor(1.0)
        // The motor we declared earlier will start running
   },
)
```
* Also see [Waypoint](https://github.com/gear-maniacs-team/Centerstage/blob/main/TeamCode/src/main/java/ro/gearmaniacs/teamcode/pursuit/Waypoint.kt)

## Key Observations

### Odometer Measurements 
* We have noticed a slight difference between our odometer measurements this season. It appears that ports 1 and 2 on the Control/Expansion Hub are software controlled and are prone to miss ticks at high speeds. If possible, try plugging your forward odometry pods into ports 0 and 3 and the strafe pod into 1 or 2.

### Chassis not accelerating straight
* We deducted from the previous problem that this might not only affect encoder readings, but also motor powering order. For this we separated our left and right side of the chassis as follows:
* The right side of the robot will be plugged into the Control Hub. The front right motor into port 0, and the rear right motor into port 3. The parallel odometers are then plugged into those ports.
* The left side of the robot will be plugged into the Expansion Hub. The front left motor into port 0, and the rear left motor into port 3. The remaining perpendicular encoder is then plugged into either port.
* **It is very important that you use a [Rev Power Distribution Block](https://www.revrobotics.com/rev-31-1293/)**
