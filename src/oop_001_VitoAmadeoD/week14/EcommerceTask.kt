package oop_001_VitoAmadeoD.week14
import java.io.File
import java.io.FileOutputStream

class BadOrderProcessor
{
    private val file = File("orders.csv")

    fun processOrder(itemName: String, basePrice: Double, customerType: String) {

        val finalPrice = when (customerType)
        {
            "REGULAR" -> basePrice
            "VIP" -> basePrice * 0.90
            else -> basePrice
        }

        println("Memproses pesanan $itemName seharga $finalPrice")

        file.appendText("$itemName,$finalPrice,$customerType\n")

        println("Email terkirim: Pesanan $itemName Anda telah dikonfirmasi!")
    }

    interface OrderRepository
    {
        fun saveOrder(itemName: String, finalPrice: Double, customerTypeLabel: String)
    }

    class CsvOrderRepository(
        private val file: File = File("orders.csv")
    ) : OrderRepository {
        override fun saveOrder(itemName: String, finalPrice: Double, customerTypeLabel: String) {
            FileOutputStream(file, true).bufferedWriter().use { writer ->
                writer.write("$itemName,$finalPrice,$customerTypeLabel")
                writer.newLine()
            }
        }
    }

    interface NotificationService
    {
        fun sendNotification(itemName: String)
    }

    class EmailNotifier : NotificationService
    {
        override fun sendNotification(itemName: String)
        {
            println("Email terkirim: Pesanan $itemName Anda telah dikonfirmasi!")
        }
    }

    interface PricingStrategy
    {
        fun calculate(price: Double): Double
    }

    class RegularPricing : PricingStrategy
    {
        override fun calculate(price: Double): Double = price
    }

    class VipPricing : PricingStrategy
    {
        override fun calculate(price: Double): Double = price * 0.90
    }

    class SafeOrderProcessor(private val repo: OrderRepository, private val notifier: NotificationService)
    {
        fun processOrder(itemName: String, basePrice: Double, pricingStrategy: PricingStrategy) {
            val finalPrice = pricingStrategy.calculate(basePrice)
            val strategyLabel = pricingStrategy::class.simpleName ?: "CUSTOM"
            println("Memproses pesanan $itemName seharga $finalPrice")
            repo.saveOrder(itemName, finalPrice, strategyLabel)
            notifier.sendNotification(itemName)
        }
    }

    fun main()
    {
        val processor = SafeOrderProcessor(repo = CsvOrderRepository(), notifier = EmailNotifier())
        processor.processOrder("Mechanical Keyboard", 1_000_000.0, RegularPricing())
        processor.processOrder("Wireless Mouse", 500_000.0, VipPricing())
    }
}
