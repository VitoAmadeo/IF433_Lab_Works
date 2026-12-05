package oop_001_VitoAmadeoD.week13
import java.io.File

fun main()
{
    println("--- Test Write Tet ---")
    val file = File("notes.txt")
    file.writeText("Line 1: Initialiatation system")
    println("File successfully written to ${file.absolutePath}")

    file.appendText("Line 2: added new configuratrion\n")
    println("Text has been appended")

    println("\n--- Test Read Text ---")
    val fullContent = file.readText()
    println("Reading All: \n$fullContent")

    println("--- Test Read Lines ---")
    val lines = file.readLines()
    lines.forEachIndexed { index, line ->
        println("The content inside $index: $line")
    }
}
