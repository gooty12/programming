import java.math.BigDecimal
import kotlin.math.abs

/**
 * Module 03 Examples: Numbers, Strings, Arrays vs Lists, Control Flow & Null Safety.
 *
 * Run at https://play.kotlinlang.org/ or in IntelliJ IDEA.
 */

fun demoNumberTraps() {
    println("=== 1. Integer Overflow & Floating-Point Precision ===")

    // 32-bit signed Int wraps around like an odometer!
    val maxInt: Int = Int.MAX_VALUE // 2_147_483_647
    println("Int.MAX_VALUE     = $maxInt")
    println("Int.MAX_VALUE + 1 = ${maxInt + 1}  <-- SILENT OVERFLOW!")

    // Fix: use Long when values can exceed ~2.14 billion
    val safeSum: Long = maxInt.toLong() + 1L
    println("Using Long        = $safeSum")

    // Floating-point base-2 representation trap
    val a = 0.1
    val b = 0.2
    val sum = a + b
    println("\n0.1 + 0.2         = $sum")
    println("0.1 + 0.2 == 0.3? : ${sum == 0.3}") // false!

    // Fix 1 (Scientific/engineering): compare with epsilon tolerance
    val eps = 1e-9
    println("Within tolerance? : ${abs(sum - 0.3) < eps}") // true!

    // Fix 2 (Money/finance): store exact integer paise OR use BigDecimal (constructed from String!)
    val exactMoney = BigDecimal("0.1") + BigDecimal("0.2")
    println("BigDecimal exact  = $exactMoney (equals 0.3? ${exactMoney == BigDecimal("0.3")})")
}

fun demoStringsAndUnicode() {
    println("\n=== 2. Characters, Unicode & Strings ===")
    val letter: Char = 'A'
    val digitChar: Char = '7'
    println("'$letter' Unicode code point: ${letter.code}")
    println("'$digitChar' as integer digit : ${digitChar.digitToInt()}") // NOT digitChar.code (which is 55!)

    // UTF-16 surprise on the JVM: emoji takes 2 UTF-16 code units (surrogate pair)!
    val rocket = "🚀"
    println("String \"$rocket\" has .length = ${rocket.length} (2 UTF-16 code units!)")

    // Building strings cleanly in a loop: StringBuilder instead of repeated `+=`
    val csv = buildString {
        for (i in 1..5) {
            if (i > 1) append(", ")
            append("S$i")
        }
    }
    println("Built with buildString: $csv")
}

fun demoArraysVsLists() {
    println("\n=== 3. Arrays vs. Lists ===")
    val arr1 = intArrayOf(10, 20, 30)
    val arr2 = intArrayOf(10, 20, 30)
    println("arr1 == arr2             : ${arr1 == arr2}  <-- Checks reference, NOT contents!")
    println("arr1.contentEquals(arr2) : ${arr1.contentEquals(arr2)}  <-- Checks contents!")

    val list1 = listOf(10, 20, 30)
    val list2 = listOf(10, 20, 30)
    println("list1 == list2           : ${list1 == list2}  <-- Lists compare contents automatically!")
}

fun demoControlFlowAndRanges() {
    println("\n=== 4. Control Flow & Ranges ===")
    val pressureBar = 8.4

    // Argument-less `when` replaces messy if / else-if / else chains cleanly
    val status = when {
        pressureBar < 0.0 -> "SENSOR FAULT"
        pressureBar < 5.0 -> "LOW"
        pressureBar <= 10.0 -> "NOMINAL"
        else -> "OVERPRESSURE ALARM"
    }
    println("Reactor pressure $pressureBar bar -> $status")

    // Ranges: `..` (inclusive), `..<` (exclusive upper bound), `downTo`, `step`
    print("Inclusive 1..5      : ")
    for (i in 1..5) print("$i ")
    println()

    print("Open-ended 0..<5    : ")
    for (i in 0..<5) print("$i ")
    println()

    print("Countdown step 2    : ")
    for (i in 10 downTo 2 step 2) print("$i ")
    println()
}

data class Address(val city: String, val pinCode: String?)
data class UserProfile(val name: String, val address: Address?)

fun shippingZone(user: UserProfile?): String {
    // Chained safe calls (`?.`) + Elvis (`?:`) with early return!
    val city = user?.address?.city?.trim() ?: return "UNKNOWN (No address on file)"

    return when (city.lowercase()) {
        "hyderabad", "warangal" -> "TELANGANA_EXPRESS"
        "bengaluru", "chennai" -> "SOUTH_METRO"
        else -> "STANDARD_NATIONAL"
    }
}

fun demoNullSafety() {
    println("\n=== 5. Null Safety & Smart Casts ===")
    val ananya = UserProfile("Ananya", Address("Warangal", "506004"))
    val guest = UserProfile("Guest", null)

    println("Ananya zone : ${shippingZone(ananya)}")
    println("Guest zone  : ${shippingZone(guest)}")
    println("Null user   : ${shippingZone(null)}")

    // Safe cast (`as?`) vs unsafe cast (`as`)
    val mystery: Any = 42
    val maybeText: String? = mystery as? String // Safely yields null instead of crashing!
    println("Safe cast 42 as? String -> $maybeText")
}

fun main() {
    demoNumberTraps()
    demoStringsAndUnicode()
    demoArraysVsLists()
    demoControlFlowAndRanges()
    demoNullSafety()
}
