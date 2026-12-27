/**
 * Module 02 Whirlwind Tour: A complete, realistic Kotlin program!
 *
 * Compare this side-by-side with `order_summary.py` and `OrderSummary.java`
 * in the same folder to see how the SAME semantics wear different syntax.
 *
 * Run at https://play.kotlinlang.org/ or in IntelliJ IDEA.
 */

// 1. Custom data type (Class): bundles related fields cleanly into one unit.
data class OrderItem(
    val name: String,
    val unitPriceRupees: Int,
    val quantity: Int,
    val category: String
)

// 2. Function with a default argument and explicit return type
fun discountRateFor(couponCode: String? = null): Double {
    // 3. `when` used as an EXPRESSION (it directly produces a value!)
    return when (couponCode?.uppercase()) {
        "WELCOME10" -> 0.10
        "FESTIVE20" -> 0.20
        null -> 0.0
        else -> 0.0
    }
}

// 4. Single-expression function using Generics: `List<OrderItem>` means "a list of OrderItems"
fun calculateSubtotal(items: List<OrderItem>): Int {
    var subtotal = 0
    for (item in items) {
        subtotal += item.unitPriceRupees * item.quantity
    }
    return subtotal
}

fun formatReceipt(
    customerName: String,
    items: List<OrderItem>,
    couponCode: String? = null
): String {
    val subtotal = calculateSubtotal(items)
    val rate = discountRateFor(couponCode)
    val discount = (subtotal * rate).toInt()
    val afterDiscount = subtotal - discount

    // 5. `if` as an EXPRESSION — no temporary mutable `var shipping` needed!
    val shipping = if (afterDiscount >= 500) 0 else 49
    val grandTotal = afterDiscount + shipping

    // 6. String templates ($variable and ${expression})
    return """
        |=== Receipt for $customerName ===
        |Items count : ${items.size}
        |Subtotal    : Rs.$subtotal
        |Discount    : -Rs.$discount (${(rate * 100).toInt()}%)
        |Shipping    : Rs.$shipping
        |---------------------------------
        |Grand Total : Rs.$grandTotal
    """.trimMargin()
}

fun main() {
    // Generic list holding OrderItem objects
    val cart: List<OrderItem> = listOf(
        OrderItem(name = "Filter Coffee Powder", unitPriceRupees = 240, quantity = 2, category = "Grocery"),
        OrderItem(name = "Ceramic Mug", unitPriceRupees = 180, quantity = 1, category = "Home")
    )

    println(formatReceipt(customerName = "Ananya", items = cart, couponCode = "welcome10"))
    println()
    println(formatReceipt(customerName = "Ananya", items = cart)) // couponCode defaults to null
}
