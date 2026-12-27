/**
 * Module 05 Examples: Default & Named Args, Extensions, Higher-Order Functions,
 * Closures (Heap Capture), Scope Functions, Inline Zero-Cost Abstractions, and Tailrec.
 *
 * Run at https://play.kotlinlang.org/ or in IntelliJ IDEA.
 */

// 1. Default parameter BEFORE a required parameter — Kotlin allows it via Named Arguments!
fun createAccount(role: String = "STANDARD", username: String, notifyEmail: Boolean = true): String {
    return "Account(user=$username, role=$role, notify=$notifyEmail)"
}

// 2. Extension Function — adds clean domain methods to types you don't own (compiles to static helper!)
fun Long.formatAsRupees(): String {
    val rupees = this / 100
    val paise = kotlin.math.abs(this % 100)
    return "Rs.$rupees.${paise.toString().padStart(2, '0')}"
}

fun String.toSlug(): String =
    this.trim()
        .lowercase()
        .replace(Regex("\\s+"), "-")

// 3. Higher-Order Function — accepting behavior as a parameter!
fun applyPricingRule(
    pricesInPaise: List<Long>,
    transform: (Long) -> Long
): List<Long> {
    val result = mutableListOf<Long>()
    for (price in pricesInPaise) {
        result.add(transform(price))
    }
    return result
}

// 4. Closure — returning a function that captures mutable local state (`count`) onto the Heap!
fun makeCounter(start: Int = 0): () -> Int {
    var count = start // Normally on Stack — compiler automatically moves into a Heap wrapper (Ref.IntRef)!
    return {
        count += 1
        count
    }
}

// 5. Inline Function — zero lambda allocation overhead + enables clean timing/retry wrappers!
inline fun <T> measureTimed(label: String, block: () -> T): T {
    val startNs = System.nanoTime()
    val result = block()
    val elapsedMs = (System.nanoTime() - startNs) / 1_000_000.0
    println("[$label] completed in ${"%.3f".format(elapsedMs)} ms")
    return result
}

// 6. Non-local return inside an inline lambda vs. labeled local return
fun findFirstNegative(numbers: List<Int>): Int? {
    numbers.forEach { num ->
        if (num < 0) return num // Non-local return: exits `findFirstNegative` because `forEach` is `inline`!
    }
    return null
}

fun collectPositivesUsingLabeledReturn(numbers: List<Int>): List<Int> {
    val positives = mutableListOf<Int>()
    numbers.forEach { num ->
        if (num <= 0) return@forEach // Local return: skips ONLY this iteration (like `continue` in a loop!)
        positives.add(num)
    }
    return positives
}

// 7. Scope Functions with Taste (`apply`, `also`, `let`)
data class HttpRequestConfig(
    var url: String = "",
    var timeoutMs: Int = 5000,
    var retries: Int = 1
)

fun demoScopeFunctions(rawEndpoint: String?) {
    // `?.let` transforms a nullable cleanly only when non-null
    val cleanUrl = rawEndpoint?.trim()?.takeIf { it.isNotEmpty() }?.let { "https://api.example.com/$it" }
        ?: "https://api.example.com/health"

    // `apply` configures an object (`this`) and returns the configured object itself
    val config = HttpRequestConfig().apply {
        url = cleanUrl
        timeoutMs = 3000
        retries = 3
    }.also {
        // `also` runs a side-effect (logging/auditing) with `it` and passes the object straight through
        println("Configured request -> $it")
    }
    println("Ready to send to: ${config.url}")
}

// 8. Tail Recursion (`tailrec`) — compiler rewrites this into a fast O(1)-stack `while` loop!
tailrec fun sumUpTo(n: Long, accumulator: Long = 0L): Long {
    if (n <= 0L) return accumulator
    return sumUpTo(n - 1L, accumulator + n) // Recursive call is the VERY LAST operation!
}

fun main() {
    println("=== 1. Default & Named Arguments ===")
    println(createAccount(username = "ananya")) // Skips `role` and `notifyEmail` safely!
    println(createAccount("ADMIN", "vikram", notifyEmail = false))

    println("\n=== 2. Extension Functions ===")
    println(19995L.formatAsRupees())
    println("  First Principles Kotlin  ".toSlug())

    println("\n=== 3. Higher-Order Functions & Trailing Lambdas ===")
    val basePrices = listOf(10_000L, 25_000L, 50_000L) // Rs.100, Rs.250, Rs.500
    val withGst = applyPricingRule(basePrices) { price -> (price * 118) / 100 }
    println("With 18% GST: ${withGst.map { it.formatAsRupees() }}")

    println("\n=== 4. Closures (Independent Captured State) ===")
    val counterA = makeCounter(start = 10)
    val counterB = makeCounter(start = 100)
    println("counterA: ${counterA()}, ${counterA()}, ${counterA()}")
    println("counterB: ${counterB()}, ${counterB()}")
    println("counterA again (untouched by B!): ${counterA()}")

    println("\n=== 5. Inline Zero-Overhead Wrapper & Non-Local Return ===")
    val sum = measureTimed("tailrec sumUpTo(1_000_000)") {
        sumUpTo(1_000_000L) // Try n=1_000_000 without `tailrec` -> instant StackOverflowError!
    }
    println("Sum 1..1_000_000 = $sum")
    println("First negative   = ${findFirstNegative(listOf(4, 2, -7, 9))}")
    println("Positives only   = ${collectPositivesUsingLabeledReturn(listOf(-2, 5, 0, 8, -1))}")

    println("\n=== 6. Scope Functions ===")
    demoScopeFunctions("  orders/recent  ")
    demoScopeFunctions(null)
}
