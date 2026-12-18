package oop_001_VitoAmadeoD.week9

fun main()
{
    val tradeHistory = listOf(
        TradeLog("BTCUSDT", "LONG", 20, 15.5, "CLOSED"),
        TradeLog("ETHUSDT", "SHORT", 10, -5.2, "CLOSED"),
        TradeLog("SOLUSDT", "LONG", 15, 24.8, "CLOSED"),
        TradeLog("BTCUSDT", "SHORT", 25, -12.4, "CLOSED"),
        TradeLog("ETHUSDT", "LONG", 10, 8.1, "OPEN"),
        TradeLog("BNBUSDT", "SHORT", 5, -2.0, "OPEN"),
        TradeLog("SOLUSDT", "SHORT", 20, 0.0, "CLOSED")
    )

    val closedTrades = tradeHistory.filter { it.status == "CLOSED" }
    val winningTrades = closedTrades.filter { it.roe > 0 }
    val losingTrades = closedTrades.filter { it.roe <= 0 }

    val topPerformersString = winningTrades
        .sortedByDescending { it.roe }
        .map { trade ->
            val sign = if (trade.roe > 0) "+" else ""
            "WIN [${trade.pair} ${trade.position}]: $sign${trade.roe}% ROE (Lev: ${trade.leverage}x)"
        }

    val worstPerformersString = losingTrades
        .sortedBy { it.roe }
        .map { trade ->
            val sign = if (trade.roe > 0) "+" else ""
            "LOSS [${trade.pair} ${trade.position}]: $sign${trade.roe}% ROE (Lev: ${trade.leverage}x)"
        }

    val uniquePairs = tradeHistory
        .map { it.pair }
        .toSet()

    println("=== CRYPTO TRADING DASHBOARD ===")
    topPerformersString.forEach { println(it) }

    worstPerformersString.forEach { println(it) }
    println("Unique Pairs: $uniquePairs")

}