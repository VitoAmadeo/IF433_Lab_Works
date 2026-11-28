package oop_001_VitoAmadeoD.week12

class InsufficientFundsException(
    val amount: Double,
    val balance: Double,
): Exception("Attempted: $amount, balance: $balance")