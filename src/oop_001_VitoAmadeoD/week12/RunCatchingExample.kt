package oop_001_VitoAmadeoD.week12

fun main()
{
    println("--- Test RunCatching ---")
    val result: Result<Int> = runCatching {
        "42X".toInt()
    }
}