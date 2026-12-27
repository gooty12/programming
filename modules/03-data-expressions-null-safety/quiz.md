# Module 03 Quiz: Data Types, Strings, Arrays & Null Safety

> **Rule:** Predict every answer *before* expanding the explanation!

---

## Part A: Numbers, Bits & Conversions

### Q1. Will It Compile? (Implicit Conversions)
Which lines compile and which fail in Kotlin?
```kotlin
val a: Int = 100
val b: Long = a              // Line 1
val c: Long = 100            // Line 2
val d: Long = a + 1L         // Line 3
val e: Double = a / 2        // Line 4
val f: Double = a / 2.0      // Line 5
```

<details>
<summary>Click to reveal answer & reasoning</summary>

- **Line 1 (`val b: Long = a`):** **FAILS!** No implicit conversion from an `Int` variable to `Long`. Must write `a.toLong()`.
- **Line 2 (`val c: Long = 100`):** **COMPILES!** An integer *literal* `100` (not an existing `Int` variable!) is directly typed as `Long` by the compiler when the target type is `Long`.
- **Line 3 (`val d: Long = a + 1L`):** **COMPILES!** `Int.plus(Long)` is explicitly overloaded in the stdlib to return `Long`.
- **Line 4 (`val e: Double = a / 2`):** **FAILS!** `a / 2` evaluates to an `Int` (`50`), which cannot be implicitly widened to `Double`.
- **Line 5 (`val f: Double = a / 2.0`):** **COMPILES!** `Int.div(Double)` returns `Double` (`50.0`).
</details>

---

### Q2. The Silent Overflow Trap
A developer wants to compute the number of milliseconds in 30 days and converts the result to `Long`:
```kotlin
val msIn30Days: Long = (30 * 24 * 60 * 60 * 1000).toLong()
println(msIn30Days)
```
Expected: `2,592,000,000`.
**What does this actually print, and WHY?!** *(Even though we converted it to `Long`!)*

<details>
<summary>Click to reveal answer & reasoning</summary>

It prints **`-1702967296`** (a NEGATIVE number!!).

**Why?** Look closely inside the parentheses: `30`, `24`, `60`, `60`, `1000` are ALL **`Int`** literals!
The compiler evaluates the multiplication using **32-bit `Int` arithmetic FIRST**:
`30 * 24 * 60 * 60 * 1000 = 2,592,000,000`, which exceeds `Int.MAX_VALUE` (`2,147,483,647`) and **overflows into `-1,702,967,296`** *before* `.toLong()` ever runs! Converting an already-corrupted negative `Int` to `Long` just produces `-1702967296L`!

**The Fix:** Make the very first operand a `Long` so the entire chain uses 64-bit arithmetic from the start:
`val msIn30Days = 30L * 24 * 60 * 60 * 1000` (or even cleaner in Kotlin stdlib: `30.days.inWholeMilliseconds`!).
</details>

---

### Q3. Money & `BigDecimal` Trap
Spot the difference between these two lines:
```kotlin
val p1 = BigDecimal(0.1)
val p2 = BigDecimal("0.1")
println(p1 == p2)
```
What does this print, and why?

<details>
<summary>Click to reveal answer & reasoning</summary>

It prints **`false`**!
- `BigDecimal(0.1)` takes the IEEE-754 `Double` literal `0.1`, which is *already* inaccurately stored in binary as `0.1000000000000000055511151231257827021181583404541015625`! `BigDecimal` faithfully preserves all those noisy garbage digits!
- `BigDecimal("0.1")` parses the exact decimal text `"0.1"` → exact `0.1`!

**Production rule:** ALWAYS construct `BigDecimal` from a `String` (or `BigDecimal.valueOf(...)`), NEVER from a raw `Double` constructor!
</details>

---

## Part B: Strings, Arrays & Control Flow

### Q4. Character Confusion
What does this print?
```kotlin
val ch: Char = '5'
println(ch.code)
println(ch.digitToInt())
println(ch + 1)
```

<details>
<summary>Click to reveal answer & reasoning</summary>

```text
53
5
6
```
- `'5'.code` is its ASCII/Unicode number: **`53`** (`'0'` is 48, so `'5'` is $48 + 5 = 53$).
- `'5'.digitToInt()` converts the digit character into its numeric value **`5`**.
- `'5' + 1` advances the character by 1 code point to the `Char` **`'6'`**! (Note: `Char + Int` returns `Char`, while `Char - Char` returns the `Int` distance between them — `'Z' - 'A' == 25`!)
</details>

---

### Q5. The Array vs. List Surprise
Predict the output:
```kotlin
val a = arrayOf("tea", "coffee")
val b = arrayOf("tea", "coffee")
val x = listOf("tea", "coffee")
val y = listOf("tea", "coffee")

println(a == b)
println(a.contentEquals(b))
println(x == y)
```

<details>
<summary>Click to reveal answer & reasoning</summary>

```text
false
true
true
```
On the JVM, arrays do not override `equals()`, so `a == b` checks whether `a` and `b` point to the exact same memory address (`false`, since two separate arrays were created!). To compare array contents, you must use `a.contentEquals(b)` (or `contentDeepEquals` for nested 2D arrays). Lists (`listOf`) compare contents automatically via `==`.
</details>

---

### Q6. Range Gotchas
Predict what each loop prints:
```kotlin
// Loop 1
for (i in 5..1) print("$i ")
println("|")

// Loop 2
for (i in 5 downTo 1 step 2) print("$i ")
println("|")

// Loop 3
for (i in 0..<3) print("$i ")
println("|")
```

<details>
<summary>Click to reveal answer & reasoning</summary>

```text
|
5 3 1 |
0 1 2 |
```
- **Loop 1:** `5..1` is an **empty range** (`..` only counts upward!), so the body executes **0 times**!
- **Loop 2:** Counts downward by 2: `5 3 1`.
- **Loop 3:** `..<` excludes the upper bound `3`: `0 1 2`.
</details>

---

## Part C: Null Safety & Short-Circuiting

### Q7. Operator Precedence Trap with Elvis (`?:`)
Predict what this prints! *(Watch the precedence carefully!)*
```kotlin
val basePrice = 100
val extraCharge: Int? = null
val total1 = basePrice + extraCharge ?: 0
val total2 = basePrice + (extraCharge ?: 0)
```
Wait — does `total1` even compile?!

<details>
<summary>Click to reveal answer & reasoning</summary>

**`total1` DOES NOT COMPILE!**
Why? `+` has **higher precedence** than `?:`! So Kotlin parses `total1` as:
`(basePrice + extraCharge) ?: 0`
And you cannot add `Int + Int?` directly!
`total2` compiles cleanly and evaluates to `100` because parentheses force `(extraCharge ?: 0)` to resolve to an `Int` first!

**Habit to build:** Always wrap `?:` in parentheses when combining it with arithmetic or string concatenation!
</details>

---

### Q8. Short-Circuit Evaluation Detective
Predict what this prints:
```kotlin
fun noisyCheck(label: String, result: Boolean): Boolean {
    println("Checked $label")
    return result
}

fun main() {
    val a = noisyCheck("A", false) && noisyCheck("B", true)
    val b = noisyCheck("C", true) || noisyCheck("D", false)
    println("a=$a, b=$b")
}
```

<details>
<summary>Click to reveal answer & reasoning</summary>

```text
Checked A
Checked C
a=false, b=true
```
- Because `noisyCheck("A", false)` returns `false`, `&&` already knows the result is `false`, so **`noisyCheck("B", true)` is NEVER called!**
- Because `noisyCheck("C", true)` returns `true`, `||` already knows the result is `true`, so **`noisyCheck("D", false)` is NEVER called!**

*(Warning: never put required side effects on the right-hand side of `&&` or `||` — they might not execute!)*
</details>

---

### Q9. Compiler Hat: Why `String` Is a Subtype of `String?`
Suppose you have a function `fun logMessage(msg: String?)` (accepts nullable `String?`).
1. Can you pass a non-null `val s: String = "OK"` into `logMessage(s)`?
2. Can you pass a nullable `val s: String? = "OK"` into `fun printUpper(msg: String)`?
3. Think geometrically (like sets!): Which set is larger — the set of all `String` values, or the set of all `String?` values?

<details>
<summary>Click to reveal answer & reasoning</summary>

1. **Yes!** Every non-null `String` is automatically a valid `String?`.
2. **No!** `String?` might hold `null`, which violates `printUpper`'s promise that `msg` is never `null`.
3. Set-theoretically:
   $$\text{String?} = \text{String} \cup \{\text{null}\}$$
   So `String` is a strict **subset (subtype)** of `String?`! You can always pass a narrower type where a wider type is expected, never the reverse without checking first. *(Remember this set-inclusion intuition — it is the secret key to Module 04's `Any`/`Nothing` AND Module 07's Generics Variance!)*
</details>
