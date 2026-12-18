package oop_001_VitoAmadeoD.week11

data class SmartDevice(var name: String, var category: String, var isOnline: Boolean = false, var powerLoad: Int = 0)

fun SmartDevice.diagnose(): String
{
    val statusText = if (isOnline) "Online" else "Offline"
    return "[DIAGNOSTIK] $name | Kategori: $category | Status: $statusText | Daya: $powerLoad Watt"
}