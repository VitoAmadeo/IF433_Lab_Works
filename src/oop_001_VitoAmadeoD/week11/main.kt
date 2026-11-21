package oop_001_VitoAmadeoD.week11

fun main()
{
    println("--- Test Extension Functions ---")
    println("Alex".addGreeting())
    println("Hi".repeatTimes(3))

    val text: String? = null
    println("is null / empty? ${text.isNullOrEmptyCustom()}")

    println("\n--- Test Apply ---")
    val user = User().apply{
        name = "Alex"
        age = 25
    }
    println(user)

    println("\n--- Test Also ---")
    val number = mutableListOf(1, 2, 3)
    number.also {
        println("Log before adding: $it")
    }.add(4)
    println("After added number 4: $number")

    println("\n--- Test With ---")
    with(user){
        println("User Detail -> Name: $name, Age: $age")
    }

    val newUser = User("Budi, 20").apply{
        age = 21
    }.also{
        println("User creation is successful: $it")
    }
}