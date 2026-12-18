package oop_001_VitoAmadeoD.week07

fun main ()
{
    println("test regular class")
    val reg1 = RegularUser("Jack", 28)
    val reg2 = RegularUser("Jack", 28)
    println(reg1)
    println("Sama? ${reg1 == reg2}")

    val reg3 = reg1.copy(age = 23)
    println(reg3)

    val (username, age) = reg1
    println("$username, $age")

    println("\n=== TEST SEALED CLASS ===")
    val response: ApiResponse = ApiResponse.Success("Data berhasil ditarik!")

    val uiMessage = when (response)
    {
        is ApiResponse.Success -> "Tampilkan: ${response.data}"
        is ApiResponse.Error -> "Munculkan alert: ${response.message}"
        is ApiResponse.Loading -> "Tampilkan Spinner"
    }
    println(uiMessage)

    println("\n=== RPG ENGINE SIMULATION ===")
    GameManager.startGame()
    GameManager.startGame()

    println("Legendary drop chance: ${ItemRarity.LEGENDARY.dropChance}%")
    val starterWeapon = Weapon.forgeStarterSword()
    println("Starter Weapon: ${starterWeapon.item}, Durability: ${starterWeapon.durability}")

    val upgradedItem = starterWeapon.item.copy(damage = 25)
    processEvent(BattleState.SafeZone)
    processEvent(BattleState.MonsterEncounter("Goblin Nakal"))
    processEvent(BattleState.LootDropped(upgradedItem))
    processEvent(BattleState.GameOver("Terkena jebakan racun"))

}