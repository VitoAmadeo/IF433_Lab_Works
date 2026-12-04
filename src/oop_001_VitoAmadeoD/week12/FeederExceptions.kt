package oop_001_VitoAmadeoD.week12

sealed class FeederException(msg: String) : Exception(msg)

class FoodEmptyException(requested: Int, available: Int) :
    FeederException("Kibble is not enough, needed $requested gr, available $available gr")

class DispenserJamException :
    FeederException("Dispenser Error")

fun dispenseKibble(requestedGram: Int, availableGram: Int, isJammed: Boolean): Int
{
    require(requestedGram > 0) { "kibble portion must be over 0 gr" }

    if (isJammed)
    {
        throw DispenserJamException()
    }
    if (requestedGram > availableGram)
    {
        throw FoodEmptyException(requestedGram, availableGram)
    }

    println("Kibble succesfully dispensed!")
    return availableGram - requestedGram
}