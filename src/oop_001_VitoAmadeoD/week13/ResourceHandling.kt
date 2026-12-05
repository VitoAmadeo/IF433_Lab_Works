package oop_001_VitoAmadeoD.week13

import java.io.File

fun main()
{
    println("--- Test Unsafe Resource Handling ---")
    val unsafeFile = File(pathname = "unsafe_logs.txt")
    val writer = unsafeFile.printWriter()
    writer.println("Log 1: Openning database connection")
    writer.println("Log 2: Writing User data")
    writer.close()
    println("Unsafe writing has been completed")
}