package oop_001_VitoAmadeoD.week12

class InsufficientFundsException(
    val amount: Double,
    val balance: Double,
): Exception("Attempted: $amount, balance: $balance")

class BankAccount(var balance: Double)
{
    fun withdraw(amount: Double)
    {
        if ( amount < 0)
        {
            throw IllegalArgumentException("Amount must be non-negative")
        }
        if ( amount > balance)
        {
            throw IllegalArgumentException("Amount must be less than balance")
        }
        balance -= amount
        println("Withdrawal successful. remaining balance: $balance")
    }
}

fun main()
{
    println("--- Test Multiple Catch ---")
    val account = BankAccount(100.0)
    try
    {
        account.withdraw(150.0)
    }
    catch (e: InsufficientFundsException)
    {
        println("Insufficient funds: ${e.message}")
    }
    catch (e: IllegalArgumentException)
    {
        println("Input not valid: ${e.message}")
    }
    catch (e: Exception)
    {
        println("Input not valid because of an unknown error: ${e.message}")
    }
}