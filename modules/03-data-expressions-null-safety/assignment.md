# Module 03 Assignment: Precision, Strings, Control Flow & Null Safety

> **Goal:** Build rock-solid instincts around numerical traps, Unicode/string building, expressive `when` blocks, and clean null-safe Kotlin — and catch subtle production bugs in an AI-written PR.

---

## Task 1: Experiment & Break [`examples/DataAndNullSafety.kt`](examples/DataAndNullSafety.kt)

1. Run `examples/DataAndNullSafety.kt` in [Kotlin Playground](https://play.kotlinlang.org/).
2. Try changing `demoNullSafety()` to test:
   - What happens if you call `shippingZone(UserProfile("Ravi", Address("   Hyderabad  ", null)))`?
   - What happens if you replace `mystery as? String` with `mystery as String`? Observe the exact runtime exception name!
   - What happens if you add `println("namaste: ${"नमस्ते".length}")` and `println("family emoji: ${"👨‍👩‍👧‍👦".length}")`? *(Discuss with your AI tutor why `"👨‍👩‍👧‍👦".length` is **11** on the JVM!!)*

---

## Task 2: Build Challenge — Chemical Sensor Log Parser & Cleaner

You receive raw telemetry strings from factory sensors, each formatted like:
`"TEMP-01 | 373.15 | K"` or `"PRESS-04 | 12.5 | BAR"` — **except real-world data is messy**:
- Extra whitespace (`"  temp-02 |  420.0 | k  "`)
- Missing/null lines (`null`)
- Corrupted numeric readings (`"TEMP-03 | ERROR | K"`)
- Unsupported units (`"TEMP-04 | 100.0 | PSI"`)

Write a clean Kotlin program with:
1. `data class SensorReading(val sensorId: String, val value: Double, val unit: String)`
2. `fun parseReading(rawLine: String?): SensorReading?`:
   - Returns `null` cleanly (no crashes!) if `rawLine` is `null`, blank, doesn't split into exactly 3 `|`-separated parts, or has a non-numeric value (`toDoubleOrNull()`!).
   - Trims and uppercases `sensorId` and `unit`.
3. `fun toKelvin(reading: SensorReading): Double?`:
   - Uses `when (reading.unit)` as an expression:
     - `"K"` → `reading.value`
     - `"C"` → `reading.value + 273.15`
     - `"F"` → `(reading.value - 32.0) * 5.0 / 9.0 + 273.15`
     - anything else → `null`
   - Also reject physically impossible temperatures below absolute zero (`< 0.0` K) by returning `null`!
4. `fun generateReport(rawLines: List<String?>): String`:
   - Uses `buildString { ... }` (NO string `+=` inside a loop!) to format a clean table showing each valid temperature sensor in Kelvin, a warning count for skipped/invalid lines, and the average temperature (handling the 0-valid-readings case without dividing by zero!).
5. **Constraint:** Zero uses of `!!` allowed anywhere in your code!

---

## Task 3: Exact Money Split Calculator (No `Double` Allowed!)

You and 2 friends split a restaurant bill of **₹1,000.00** equally.
Notice: $1000 / 3 = 333.3333\dots$! If you naively give everyone `₹333.33`, then $333.33 \times 3 = ₹999.99$ — **1 paisa vanished into thin air!**

Write a function:
```kotlin
fun splitBillInPaise(totalPaise: Long, people: Int): List<Long>
```
- **Rule 1:** Uses exact `Long` integer paise (NO `Double`/`Float`!).
- **Rule 2:** The sum of the returned list MUST equal `totalPaise` *to the exact paisa* (conservation of mass/money!). Distribute the remainder paise (`totalPaise % people`) +1 paisa each to the first `remainder` people.
  - Example: `splitBillInPaise(100_000L, 3)` → `[33334, 33333, 33333]` (sum = `100000`!).
- **Rule 3:** Format paise cleanly into `"Rs.333.34"` (careful with single-digit paise like `1005` paise → `"Rs.10.05"`, NOT `"Rs.10.5"`!).

---

## Task 4: Review the AI's PR (Agentic-Era Challenge)

An AI agent submitted this Pull Request for an **E-Commerce Coupon & Invoice Module**. Find **every single bug and bad practice** (there are at least **7 distinct issues** hiding in these 30 lines!):

```kotlin
// AI-Generated Pull Request — Review like a ruthless Staff Engineer!
data class Customer(val id: String, var email: String?, val tier: String?)

fun sendInvoice(customer: Customer?, itemPrices: DoubleArray, taxRate: Double): String {
    var total = 0.0
    for (i in 0..itemPrices.size) {
        total += itemPrices[i]
    }

    // Check if bill qualifies for exact Rs.300 promo bundle
    if (total == 300.0) {
        total -= 25.0
    }

    val grandTotal = total + total * taxRate
    val email = customer!!.email!!

    var lineItemsReport = ""
    for (price in itemPrices) {
        lineItemsReport += "Item: Rs.$price\n"
    }

    val badge = if (customer.tier == "GOLD") "VIP" else if (customer.tier == "SILVER") "PLUS" else "BASIC"

    // Check if two recent orders had identical amounts
    val lastTwoA = doubleArrayOf(100.0, 200.0)
    val lastTwoB = doubleArrayOf(100.0, 200.0)
    val duplicateFlag = (lastTwoA == lastTwoB)

    return "Sent to $email [$badge] (dup=$duplicateFlag)\n$lineItemsReport\nTotal: Rs.$grandTotal"
}
```

**Deliverable:**
1. List every bug/smell you found, explain *why* it breaks (off-by-one range! `Double` money & `==`! `!!` NPE crashes! `Array ==` reference check! `+=` string loop! `if/else if` ladder!), and classify each as **Crash Bug**, **Silent Wrong Answer**, or **Performance / Taste Issue**.
2. Rewrite `sendInvoice` cleanly in idiomatic, null-safe Kotlin!

---

## Check Your Work with Your AI Tutor
Ask Antigravity:
> *"Review my solutions for Module 03 Tasks 2, 3, and 4. For Task 3, try throwing tricky edge cases at my `splitBillInPaise` and paise formatter (like `0`, `5`, `105` paise, or `people = 1`). For Task 4, check if I caught all 7 issues!"*
