package org.firstinspires.ftc.teamcode.components.hardware

import com.acmerobotics.dashboard.config.Config
import com.qualcomm.hardware.lynx.LynxModule
import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.configuration.LynxConstants

@Config
class RobotHardware {

	private lateinit var controlHub: LynxModule
	private lateinit var modules: List<LynxModule>


	fun init(hardwareMap: HardwareMap) {
		// --- Enable automatic bulk caching ---
		modules = hardwareMap.getAll(LynxModule::class.java)
		modules.forEach { it.bulkCachingMode = LynxModule.BulkCachingMode.AUTO }
		modules.forEach {
			if (it.isParent && LynxConstants.isEmbeddedSerialNumber(it.serialNumber))
				controlHub = it
		}

	}

}
