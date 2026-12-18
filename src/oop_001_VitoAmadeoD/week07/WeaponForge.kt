package oop_001_VitoAmadeoD.week07

class Weapon private constructor(val item: GameItem, val durability: Int)
{
    companion object
    {
        fun forgeStarterSword(): Weapon
        {
            return Weapon(item = GameItem("Pedang Kayu Bapuk", damage = 5, rarity = ItemRarity.COMMON), durability = 50)
        }

        fun forgeEpicSword(): Weapon
        {
            return Weapon(item = GameItem("Pedang Naga Api", damage = 65, rarity = ItemRarity.EPIC), durability = 150)
        }
    }
}