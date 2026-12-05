package oop_001_VitoAmadeoD.week13

import java.io.File

fun main() {
    println("--- Test Unsafe Resource Handling ---")
    val unsafeFile = File("unsafe_logs.txt")
    val writer = unsafeFile.printWriter()
    writer.println("Log 1: Openning database connection")
    writer.println("Log 2: Writing User data")
    writer.close()
    println("Unsafe writing has been completed")

    println("\n--- Test Safe Resource Handling ---")
    val safeFile = File("safe_logs.txt")
    safeFile.printWriter().use { out ->
        for (i in 1..100) {
            out.println("Safe Log entry #$i: System status OK.")
        }
    }

    println("\n--- Test Buffered Rendering ---")
    safeFile.bufferedReader().use { reader ->
        reader.lineSequence().take(5).forEach { line ->
            println("Stream Read: $line")
        }
    }
}