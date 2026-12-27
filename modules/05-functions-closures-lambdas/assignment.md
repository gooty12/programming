# Module 05 Assignment: Higher-Order Utilities, Closures & PR Review

> **Goal:** Build reusable, zero-overhead abstractions using higher-order functions, extensions, closures, and `tailrec` — read real Kotlin stdlib code — and audit an AI-written PR for subtle closure, `inline`, and readability bugs.

---

## Task 1: Run & Probe [`examples/FunctionsDeepDive.kt`](examples/FunctionsDeepDive.kt)

1. Run [`examples/FunctionsDeepDive.kt`](examples/FunctionsDeepDive.kt) in [Kotlin Playground](https://play.kotlinlang.org/).
2. Try two deliberate break-it experiments:
   - Remove the `tailrec` keyword from `sumUpTo` and run `sumUpTo(1_000_000L)`. Watch `StackOverflowError` happen live! Put `tailrec` back and watch it finish instantly!
   - In `createAccount(...)`, try calling `createAccount("ananya")` (without `username =`) and read the exact compiler error message.

---

## Task 2: Build Challenge — Reusable `retry` & Sensor Pipeline Toolkit

Build a small, super-clean functional utility file in Kotlin Playground:

1. **Write an `inline` Higher-Order Function `retry`:**
   ```kotlin
   inline fun <T> retry(
       maxAttempts: Int = 3,
       onFailure: (attempt: Int, error: Exception) -> Unit = { _, _ -> },
       action: (attempt: Int) -> T
   ): T
   ```
   - Runs `action(attempt)` for `attempt` in `1..maxAttempts`.
   - If `action` succeeds, returns its result immediately!
   - If `action` throws an `Exception`, calls `onFailure(attempt, e)`. If it was the final attempt (`attempt == maxAttempts`), rethrows `e`!
   - Test it in `main()` using a **closure** (`var callCount = 0`) that simulates a flaky API failing on attempts 1 & 2 and succeeding with `"200 OK"` on attempt 3!
   - Notice how trailing-lambda syntax lets callers write:
     ```kotlin
     val response = retry(maxAttempts = 3, onFailure = { i, e -> println("Attempt $i failed: ${e.message}") }) { attempt ->
         // flaky operation
     }
     ```
2. **Write 2 Clean Extension Functions:**
   - `fun Double.kelvinToCelsius(): Double`
   - `fun List<Double>.movingAverage(windowSize: Int): List<Double>` (e.g., for sensor smoothing: `[10.0, 20.0, 30.0, 40.0].movingAverage(2)` → `[15.0, 25.0, 35.0]`; handle `windowSize <= 0` or `windowSize > size` cleanly!).
3. **Write a `tailrec` Function:**
   - `tailrec fun gcd(a: Long, b: Long): Long` implementing Euclid's Greatest Common Divisor algorithm (`gcd(a, 0) = abs(a)`, else `gcd(b, a % b)`). Verify it compiles with zero compiler warnings!

---

## Task 3: Read Real Code Lab — Deconstructing Kotlin's Stdlib

Read these three real Kotlin standard library patterns (from `kotlinlang.org/docs/scope-functions.html` and `Standard.kt`):

```kotlin
// 1.
public inline fun <T> T.takeUnless(predicate: (T) -> Boolean): T? {
    return if (!predicate(this)) this else null
}

// 2.
public inline fun <T, R> with(receiver: T, block: T.() -> R): R {
    return receiver.block()
}

// 3.
public inline fun repeat(times: Int, action: (Int) -> Unit) {
    for (index in 0 until times) {
        action(index)
    }
}
```

**Answer in your own words:**
1. Look at `with(receiver, block)` vs. `receiver.run(block)`. Why is `with` a normal function (`with(obj) { ... }`) while `run` is an extension function (`obj.run { ... }`)? When is `obj?.run { ... }` vastly more convenient than `with(obj) { ... }`?
2. Write an example using `takeUnless` to clean up an incoming coupon code (turning blank strings like `"   "` into `null` in one fluent expression!).
3. Inside `repeat(10) { i -> if (i == 5) return }`, why does a bare `return` compile cleanly, and what does it exit?

---

## Task 4: Review the AI's PR (Agentic-Era Challenge)

An AI agent was asked to build an **Event Rate Limiter & Notification Pipeline**. Look closely — **there are 6 real bugs, performance mistakes, and readability anti-patterns** hidden in this PR!

```kotlin
// AI-Generated Pull Request — Review with extreme care!
data class Alert(var title: String, var severity: String, var sent: Boolean = false)

// 1. Claims to be a "high-performance" helper
inline fun computeDiscountedTotal(price: Double, discountPct: Double): Double {
    val discount = price * (discountPct / 100.0)
    val subtotal = price - discount
    val tax = subtotal * 0.18
    return subtotal + tax
}

// 2. Claims to be tail-recursive for millions of alerts
tailrec fun countUrgent(alerts: List<Alert>, index: Int = 0): Int {
    if (index >= alerts.size) return 0
    val current = if (alerts[index].severity == "URGENT") 1 else 0
    return current + countUrgent(alerts, index + 1)
}

// 3. Notification dispatcher — spot the non-local return trap + scope function abuse!
fun dispatchAll(alerts: List<Alert?>): Int {
    var dispatched = 0
    alerts.forEach { maybeAlert ->
        maybeAlert?.let { alert ->
            alert.apply {
                if (severity == "IGNORED") return dispatched // <-- WATCH THIS LINE!!
                run {
                    sent = true
                    dispatched += 1
                    also {
                        println("Sent: ${it.title}")
                    }
                }
            }
        }
    }
    return dispatched
}

// 4. Default param ordering / confusing boolean call site
fun formatAlert(urgent: Boolean = false, uppercase: Boolean = false, includeTimestamp: Boolean = true, title: String): String {
    val body = if (uppercase) title.uppercase() else title
    return if (urgent) "[URGENT] $body" else body
}
```

**Your Code Review Task:**
1. Find **all 6 issues** (Hint: check the **catastrophic early-exit bug** in `dispatchAll` when an `"IGNORED"` alert appears first in the list! Check why `countUrgent` WILL still crash with `StackOverflowError` despite `tailrec`! Check the useless `inline` on `computeDiscountedTotal`! Check the nested `let -> apply -> run -> also` spaghetti! Check `includeTimestamp` unused + `formatAlert` parameter ergonomics! Check `Double` money math in `computeDiscountedTotal`!).
2. Rewrite `countUrgent` (truly `tailrec` with an accumulator!) and `dispatchAll` cleanly in idiomatic, readable Kotlin!

---

## Check Your Work with Your AI Tutor
Ask Antigravity:
> *"Review my solutions for Module 05 Tasks 2, 3, and 4. For Task 2's `retry`, try breaking it with tricky cases (like `maxAttempts = 0` or `action` returning `null` when `T` is nullable!). For Task 4, check if I caught the non-local `return` bug in `dispatchAll` and every other issue."*
