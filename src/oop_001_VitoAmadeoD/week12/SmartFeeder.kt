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

    try
    {
        currentKibbleStock = dispenseKibble(
            requestedGram = 80,
            availableGram = currentKibbleStock,
            isJammed = false
        )
    } catch (e: DispenserJamException) {
        println("Alert: ${e.message}")
    } catch (e: FoodEmptyException) {
        println("Alert: ${e.message}")
    } catch (e: Exception) {
        println("There is an error: ${e.message}")
    } finally {
        println("Routine dispenser checker successful")
    }

    runCatching{
        dispenseKibble(requestedGram = 30,  availableGram = 1000,  isJammed = false)
    }.onSuccess { newStock -> currentKibbleStock = newStock
        println("Makan sore sukses! Sisa stok kibble: $currentKibbleStock gr")
    }.onFailure { error -> println("Peringatan ke Pemilik: ${error.message}")
        println("(Opsional: Berikan chicken jerky secara manual)")
    }
}