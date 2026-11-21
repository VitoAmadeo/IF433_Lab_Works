package oop_001_VitoAmadeoD.week11

fun main()
{
    println("--- Test Extension Functions ---")
    println("Alex".addGreeting())
    println("Hi".repeatTimes(3))

    val text: String? = null
    println("is null / empty? ${text.isNullOrEmptyCustom()}")

    println("--- Test Apply ---")
    val user = User().apply{
        name = "Alex"
        age = 25
    }
    println(user)
}