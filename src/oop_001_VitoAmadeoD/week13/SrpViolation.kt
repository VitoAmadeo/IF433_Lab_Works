package oop_001_VitoAmadeoD.week13

data class User(val name: String,val email: String, val age: Int)

class UserManager
{
    fun validateUser(user: User): Boolean
    {
        return user.email.contains("@") && user.age >= 18
    }

    fun saveUserToDatabase(user: User)
    {
        println("Insert into user values('${user.name}','${user.email}')")

    }

    fun sendWelcomeEmail(user: User)
    {
        println("Sending Welcome to: ${user.email}")
    }
}