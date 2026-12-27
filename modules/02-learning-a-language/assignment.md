# Module 02 Assignment: Whirlwind Tour, Official Docs & Code Review

> **Goal:** Practice the 3-Pass Code Reading technique, write your first idiomatic Kotlin program, decode official docs, and review an AI-written Pull Request.

---

## Task 1: Run & Compare Three Languages Side-by-Side

1. Run the Python version locally:
   ```bash
   python3 modules/02-learning-a-language/examples/order_summary.py
   ```
2. Run [`examples/OrderSummary.kt`](examples/OrderSummary.kt) in [Kotlin Playground](https://play.kotlinlang.org/) (or IntelliJ IDEA).
3. Open [`examples/OrderSummary.java`](examples/OrderSummary.java) right next to `OrderSummary.kt`.
4. **Answer in a short note:**
   - Look closely at `OrderSummary.kt`: **What happens if `cart` is empty (`emptyList()`)?** What Grand Total does it print? Is that a real-world business logic bug? *(Hint: check the `shipping` line!)*
   - List 3 things Kotlin expressed more cleanly or safely than Java in this exact program.
   - List 1 thing where Python was shorter, and explain the compile-time safety trade-off Python gave up to get that brevity.

---

## Task 2: Official Docs Scavenger Hunt (`kotlinlang.org/docs/`)

Open [Basic syntax](https://kotlinlang.org/docs/basic-syntax.html) and [Idioms](https://kotlinlang.org/docs/idioms.html). Find the exact idiomatic Kotlin way to write each of the following, and test all 5 inside a single `main()` function in Kotlin Playground:

1. Read-only list creation (`listOf`) and filtering only positive numbers in one expression.
2. Checking whether a number `x` lies between `1` and `100` inclusive using the `in` operator.
3. Iterating over a list while having access to **both** the index and the item (`withIndex()` or `indices`).
4. A single-expression function `isFreeShipping(subtotal: Int)` returning `Boolean`.
5. A read-only `Map<String, Int>` mapping city names to delivery days (`"Hyderabad" to 2`, `"Warangal" to 3`, `"Bengaluru" to 1`), and safely looking up a city that isn't in the map.

---

## Task 3: Build Challenge — Mini Reactor / Kitchen Batch Calculator

Write a clean, idiomatic Kotlin program (runnable in Kotlin Playground) that calculates a **Recipe / Batch Scaling Report**:

**Requirements:**
1. Create a `data class Ingredient(val name: String, val amountGrams: Double, val costPerKgRupees: Double)`.
2. Write a function `scaleRecipe(ingredients: List<Ingredient>, targetServings: Int, baseServings: Int = 4): List<Ingredient>` that returns a new list of scaled ingredients.
   - Hint: think carefully about `targetServings / baseServings` — avoid integer division bugs!
3. Write a function `batchCostRupees(ingredients: List<Ingredient>): Double` to compute total batch cost.
4. Write a function `costTier(totalCost: Double): String` using **`when` as an expression**:
   - `< 200.0` → `"Budget"`
   - `in 200.0..500.0` → `"Standard"`
   - `> 500.0` → `"Premium"`
5. Print a clean formatted summary using string templates and named arguments.
6. **Edge-case check:** What should your code do if `baseServings <= 0` or `ingredients` is empty? Handle it thoughtfully!

---

## Task 4: Review the AI's PR (Agentic-Era Challenge)

You asked an AI agent to write a Kotlin utility for calculating a **Gym Membership Renewal Quote**. Here is the Pull Request the AI submitted:

```kotlin
// AI-Generated Pull Request — Spot EVERY bug, semantic trap, and Kotlin anti-pattern!
class Member(var name: String, var plan: String, var months: Int)

fun calculateQuote(member: Member, referralCode: String): String {
    var monthlyPrice = 0
    if (member.plan == "BASIC") {
        monthlyPrice = 1000
    } else if (member.plan == "PRO") {
        monthlyPrice = 2000
    } else {
        monthlyPrice = 1000
    }

    var baseTotal = monthlyPrice * member.months

    // 15% discount if signing up for 6+ months
    var discountPercent = 0
    if (member.months >= 6) {
        discountPercent = 15
    }
    var discount = baseTotal * (discountPercent / 100)

    var referralBonus = 0
    if (referralCode != "") {
        referralBonus = 250
    }

    var finalAmount = baseTotal - discount - referralBonus
    return "Quote for " + member.name + ": Rs." + finalAmount
}
```

**Your Code Review Task:**
Put on your senior engineer hat and write a crisp PR review identifying **at least 6 concrete problems** — separating:
- **Critical Logic / Semantic Bugs** (there is a *devastating* math bug AND an edge-case bug that can make the gym owe the customer money, plus an invalid plan bug!)
- **Kotlin Design & Readability Issues** (`var` everywhere, `class` vs `data class`, `if/else` statements vs `when` expressions, nullable vs empty string `""` for missing referral code, string concatenation vs templates).

Then rewrite `calculateQuote` cleanly in idiomatic Kotlin!

---

## Check Your Work with Your AI Tutor
Paste your PR review and rewritten code into Antigravity and ask:
> *"Compare my PR review of Task 4 against every real bug in the AI's code. Did I catch the integer-division bug and all edge cases? Critique the taste and clarity of my Kotlin rewrite."*
