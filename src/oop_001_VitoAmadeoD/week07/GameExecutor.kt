package oop_001_VitoAmadeoD.week07

fun processEvent(event: BattleState)
{
    when (event)
    {
        is BattleState.SafeZone -> println("Kamu berada di SafeZone. Aman untuk beristirahat.")
        is BattleState.MonsterEncounter -> println("Awas! Muncul monster: ${event.monsterName}")
        is BattleState.LootDropped -> println("Mendapat loot: ${event.item.name} (Rarity: ${event.item.rarity})")
        is BattleState.GameOver -> println("Game Over! Alasan: ${event.reason}")
    }
}