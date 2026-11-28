package oop_001_VitoAmadeoD.week12

fun main()
{
    println("--- Test RunCatching ---")
    val result: Result<Int> = runCatching {
        "42X".toInt()
    }

    val safeCalue = result.getOrElse {-1}
    println("Safe Value (getOrElse): $safeCalue")

    val recovered = result.recover {0}.getOrNull()
    println("Recovered Value: $recovered")

    runCatching {
        "100".toInt()
    }.onSuccess{ v ->
        println("Sucessfully converted: $v")
    }.onFailure { e ->
        println("Error: ${e.message}")
    }
}