package oop_001_VitoAmadeoD.week12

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

fun main()
{
    var currentKibbleStock = 50
}