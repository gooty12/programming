# Module 02 Quiz: How to Learn Any Language

> **Rule:** Think through every answer before expanding the solution!

---

## Part A: Syntax vs. Semantics & Language Design

### Q1. Same Syntax, Different Semantics
Look at this snippet:
```text
val x = 7 / 2
```
(Or `x = 7 / 2` in Python.)
1. What is `x` in **Kotlin**? What is its type?
2. What is `x` in **Python 3**? What is its type?
3. How do you get the *other* behavior in each language?

<details>
<summary>Click to reveal answer & reasoning</summary>

1. In **Kotlin**: `7` and `2` are both `Int`, so `/` performs **integer division**. `x` is `3` (type `Int`).
2. In **Python 3**: `/` *always* performs **true (floating-point) division**. `x` is `3.5` (type `float`).
3. Getting the opposite behavior:
   - In **Kotlin**, to get `3.5`, make at least one operand a `Double`: `7.0 / 2` or `7.toDouble() / 2`.
   - In **Python 3**, to get integer floor division `3`, use `7 // 2`.

**Bonus subtlety:** Try `-7 / 2` in Kotlin vs `-7 // 2` in Python! Kotlin truncates *toward zero* (`-3`), while Python floors *toward negative infinity* (`-4`)! Same concept, subtly different edge-case semantics!
</details>

---

### Q2. Expressions vs. Statements
Why does the following Kotlin code **fail to compile**?
```kotlin
val status = if (temperature > 100) {
    "BOILING"
}
```
Yet this version **compiles cleanly**?
```kotlin
if (temperature > 100) {
    println("BOILING")
}
```

<details>
<summary>Click to reveal answer & reasoning</summary>

- In the first snippet, `if` is used as an **expression** whose result is being assigned to `val status`. Put on your compiler hat: *what value would `status` hold if `temperature <= 100`?* Without an `else` branch, `status` would have no value at all! So the compiler **requires** an `else` branch whenever `if` is used as an expression.
- In the second snippet, the result of `if` is ignored (used purely as a **statement** for its side effect `println`), so `else` is optional.
</details>

---

### Q3. Why Static Type Inference Isn't Dynamic Typing
A friend looks at Kotlin code:
```kotlin
var price = 250
```
and says: *"Oh, cool! Just like Python, Kotlin doesn't have static types — you didn't write `Int`, so you can assign `"free"` to `price` on the next line!"*

Is your friend right? Explain the exact difference between **type inference** and **dynamic typing**.

<details>
<summary>Click to reveal answer & reasoning</summary>

Your friend is **wrong**!
- **Type Inference (Kotlin):** The compiler deduces at **compile time** that `price` has type `Int` from the initial value `250`, and locks it in forever. Writing `price = "free"` on the next line causes an immediate **compile-time error** (`Type mismatch: inferred type is String but Int was expected`). You get *conciseness without giving up compile-time safety*.
- **Dynamic Typing (Python):** Variables themselves have no fixed type; only *values* carry types at runtime. Rebinding `price = "free"` is completely legal in Python — and any mismatch only explodes later at runtime when something tries `price * 2` (or worse, silently produces `"freefree"`!).
</details>

---

### Q4. Decoding an Unfamiliar Language (Applying the 4 Axes)
You have **never** seen the programming language **Rust** before. Using the 4 Universal Axes, read this 8-line Rust snippet and predict what it prints — without Googling!

```rust
fn apply_tax(amount: f64, rate: f64) -> f64 {
    let tax = amount * rate;
    amount + tax
}

fn main() {
    let mut total = apply_tax(100.0, 0.18);
    total += 2.0;
    println!("Total: {}", total);
}
```
1. Which variable is read-only (`val`-like), and which is mutable (`var`-like)? How can you tell?
2. What does `f64` most likely correspond to in Kotlin?
3. Notice there is no `return` keyword on `amount + tax`, and no semicolon at the end of that line! What is that syntax expressing?
4. What does it print?

<details>
<summary>Click to reveal answer & reasoning</summary>

1. `let tax = ...` is **read-only** (like Kotlin's `val`), while `let mut total = ...` is **mutable** (like Kotlin's `var` — `mut` = mutable!).
2. `f64` = 64-bit floating-point number → **`Double`** in Kotlin!
3. In Rust, the final expression in a block (without a trailing `;`) is automatically the **return value** of that block/function! (Very similar to Kotlin's expression-oriented philosophy!)
4. Prints: `Total: 120` (100.0 + 18.0 + 2.0 = 120.0).

**Notice what just happened:** You just read a brand-new language accurately on your very first try because you recognized the **4 Axes** instead of panicking at unfamiliar keywords!
</details>

---

## Part B: Predict the Output & Spot the Subtlety

### Q5. Reading `when` + Safe Calls
Look back at `discountRateFor` in `examples/OrderSummary.kt`:
```kotlin
fun discountRateFor(couponCode: String? = null): Double {
    return when (couponCode?.uppercase()) {
        "WELCOME10" -> 0.10
        "FESTIVE20" -> 0.20
        null -> 0.0
        else -> 0.0
    }
}
```
1. What does `discountRateFor("Welcome10")` return?
2. What does `discountRateFor("  WELCOME10 ")` return? *(Look closely!)*
3. Notice `null -> 0.0` and `else -> 0.0` both return `0.0`. If you deleted the `null -> 0.0` line, would the code still compile and behave identically? Why or why not?

<details>
<summary>Click to reveal answer & reasoning</summary>

1. `0.10` (`"Welcome10".uppercase()` becomes `"WELCOME10"`).
2. **`0.0`!** Because we called `.uppercase()` without `.trim()`, the spaces stay in `"  WELCOME10 "`, so it misses the match and hits `else`! *(Real-world bug! Always `.trim().uppercase()` user-entered coupon codes!)*
3. **Yes**, deleting `null -> 0.0` still compiles and behaves identically because `else` acts as the catch-all for any unmatched value, including `null`. Keeping `null -> 0.0` was purely a readability choice to signal *"no coupon is distinct from an unknown coupon"*.
</details>

---

### Q6. Generics Angle Brackets
Which of the following lines will the Kotlin compiler **reject**?

```kotlin
val scores: List<Int> = listOf(95, 88, 72)
val names = listOf("Asha", "Vikram")
val mixed: List<Int> = listOf(10, "20", 30)
val empty: List<String> = emptyList()
```

<details>
<summary>Click to reveal answer & reasoning</summary>

Line 3 (`val mixed: List<Int> = listOf(10, "20", 30)`) is **rejected at compile time**!
- `List<Int>` promises every element is an `Int`. `"20"` is a `String`, not an `Int`.
- Lines 1, 2 (inferred as `List<String>`), and 4 (type parameter `String` inferred for `emptyList<String>()`) all compile cleanly!
</details>

---

### Q7. Official Docs Vocabulary Check
On [kotlinlang.org/docs/basic-syntax.html](https://kotlinlang.org/docs/basic-syntax.html), you see the sentence:
> *"A function body can be an expression. Its return type is inferred."*
> `fun sum(a: Int, b: Int) = a + b`

Why can Kotlin infer the return type of a **single-expression** function (`= a + b`), yet **requires** an explicit return type for a **block-body** function (`{ return a + b }`)? Put on your compiler/code-reader hat!

<details>
<summary>Click to reveal answer & reasoning</summary>

Think like someone **reading** a 40-line block function (and like the compiler building public APIs):
1. In a 1-line expression function `fun sum(a: Int, b: Int) = a + b`, the return type is glaringly obvious at a glance.
2. In a 50-line block function with 4 different `return` statements scattered inside nested `if`/`when` blocks, inferring the return type would force **every human reader** to scan all 50 lines just to know what the function returns — AND accidentally changing one `return` inside the body could silently change the function's public contract and break callers across the entire codebase!

Kotlin's rule is pure engineering taste: *concise when obvious, explicit at real abstraction boundaries*.
</details>
