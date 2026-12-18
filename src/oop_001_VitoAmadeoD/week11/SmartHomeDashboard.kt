package oop_001_VitoAmadeoD.week11

fun main()
{
    val homeDevices = mutableListOf<SmartDevice>()

    SmartDevice(name = "Philips WiZ Living Room", category = "Lighting", isOnline = true, powerLoad = 12).apply {
    }.also { device ->
        homeDevices.add(device)
    }

    SmartDevice("Ezviz Outdoor", "Camera")
        .apply{
            isOnline = true
            powerLoad = 5
        }
        .also { device ->
            println("(LOG) Kamera terhubung")
            homeDevices.add(device)
        }

    val acDevice = run {
        SmartDevice("Daikin Inverter (Kabel 3x2.5)", "HVAC", false, 800)
    }
    homeDevices.add(acDevice)
    homeDevices.add(SmartDevice("Picolo's Auto Feeder", "Pet Care", true, 10))

    val searchResult = homeDevices.find { it.category == "Camera" }
    searchResult?.let { foundDevice ->
        println(foundDevice.diagnose())
    }

    with(homeDevices)
    {
        println("=== SMART HOME SUMMARY ===")
        println("Total perangkat terdaftar: ${this.size}")
    }

    val totalPower = homeDevices.run{
        sumOf { it.powerLoad }
    }
    println("Total daya seluruh perangkat: $totalPower Watt")

    println("\n=== DEVICE DIAGNOSTICS ===")
    homeDevices.forEach { device ->
        println(device.diagnose())}
}