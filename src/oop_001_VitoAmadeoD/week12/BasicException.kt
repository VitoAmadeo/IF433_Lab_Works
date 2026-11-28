package oop_001_VitoAmadeoD.week12

fun divide(a: Int, b: Int): Int
{
    try
    {
        return a / b
    }
    catch (e: ArithmeticException)
    {
        println("Error: ${e.message}")
        return -1
    }
    finally
    {
        ("Division attempt finished")
    }
}

fun main()
{
    println("--- Test Try as Expression ---")
    val inputString = "123A"
    val result: Int = try
    {
        Integer.parseInt(inputString)
    }
    catch (e: NumberFormatException)
    {
        -1
    }
    println("The result is $result")
}