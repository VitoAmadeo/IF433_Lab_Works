package oop_001_VitoAmadeoD.week11

fun main()
{
    val homeDevices = mutableListOf<SmartDevice>()

    SmartDevice(name = "Philips WiZ Living Room", category = "Lighting", isOnline = true, powerLoad = 12).apply {
    }.also { device ->
        homeDevices.add(device)
    }
}