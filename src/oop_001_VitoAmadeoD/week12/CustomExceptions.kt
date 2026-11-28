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