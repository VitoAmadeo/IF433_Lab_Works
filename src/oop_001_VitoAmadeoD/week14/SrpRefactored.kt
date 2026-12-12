package oop_001_VitoAmadeoD.week14

class UserValidator
{
    fun validate(user: User): Boolean = user.email.contains("@") && user.age >= 18
}
class UserRepository
{
    fun save(user: User)
    {
        println("Saving user ${user.name} to database")
    }
}

class EmailServise
{
    fun sendWelcome(user: User)
    {
        println("Welcome email -> ${user.email}")
    }
}