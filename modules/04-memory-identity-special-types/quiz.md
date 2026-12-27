# Module 04 Quiz: Memory, Identity, Lifecycle & Special Types

> **Rule:** Draw the Stack and Heap arrows on scratch paper before peeking at any answer!

---

## Part A: Stack, Heap & References

### Q1. Stack Frame Lifecycle
Trace this program and answer:
```kotlin
fun createGreeting(name: String): String {
    val prefix = "Hello, "
    val full = prefix + name
    return full
}

fun main() {
    val msg = createGreeting("Ananya")
    println(msg)
}
```
1. After `createGreeting("Ananya")` finishes and returns to `main()`, does the local variable `prefix` still exist on the Stack?
2. Does the `"Hello, Ananya"` String object created inside `createGreeting` still exist on the Heap when `println(msg)` runs? Why wasn't it destroyed when `createGreeting`'s Stack Frame disappeared?
3. What happens to `"Hello, Ananya"` *after* `main()` finishes?

<details>
<summary>Click to reveal answer & reasoning</summary>

1. **No!** `prefix` was a local variable inside `createGreeting`'s Stack Frame. The instant `createGreeting` returned, its Stack Frame was popped and destroyed.
2. **Yes!** The `String` object `"Hello, Ananya"` lives on the **Heap**. Returning `full` copied its Heap address into `main()`'s local variable `msg`. Because `msg` (a live GC Root on `main`'s Stack Frame) still points to it, the Garbage Collector keeps it alive!
3. Once `main()` ends (and the JVM exits), all program memory is reclaimed by the Operating System. (Even if `main` stayed running and `msg` went out of scope, the Heap object would become unreachable and eligible for GC.)
</details>

---

### Q2. Pass-by-Value of References (Kotlin & Python)
Predict the exact output of this **Python** snippet:
```python
def f(nums, x):
    nums.append(99)
    nums = [0, 0, 0]
    nums.append(100)
    x = 500

my_nums = [1, 2]
my_x = 10
f(my_nums, my_x)
print(my_nums, my_x)
```

<details>
<summary>Click to reveal answer & reasoning</summary>

Prints: **`[1, 2, 99] 10`**!

Trace the arrows:
1. Initially, both `my_nums` and `nums` point to Heap list `[1, 2]`.
2. `nums.append(99)` mutates that shared Heap list → now `[1, 2, 99]`.
3. `nums = [0, 0, 0]` **rebinds** the local arrow `nums` to a brand-new Heap list `[0, 0, 0]`. `my_nums` still points to `[1, 2, 99]`!
4. `nums.append(100)` only modifies `[0, 0, 0, 100]` (which dies when `f` returns!).
5. `x = 500` only rebinds the local arrow `x`; `my_x` stays `10`.
</details>

---

### Q3. Why Garbage Collection Doesn't Prevent *Every* Memory Leak!
A developer says: *"Kotlin runs on the JVM with a Garbage Collector, so it's impossible to have a memory leak in Kotlin!"*

Give a concrete 5-line example of how a Kotlin/JVM program **can** still leak memory until it crashes with `OutOfMemoryError`!

<details>
<summary>Click to reveal answer & reasoning</summary>

The GC can ONLY free **unreachable** objects! If your code accidentally keeps a live reference to objects you'll never need again (for example, appending every incoming request forever into a top-level/global cache list or map without ever evicting old entries):
```kotlin
object RequestAuditLog {
    val allPayloads = mutableListOf<ByteArray>() // Lives for the entire process!
}
// Every HTTP request calls: RequestAuditLog.allPayloads.add(hugePayload)
```
Because `RequestAuditLog` is a global singleton (a GC Root), every `ByteArray` stays **reachable forever** — the GC is forbidden from freeing them, and RAM grows until `OutOfMemoryError`!

**Mental model:** GC prevents *dangling pointers* and *forgotten `free()`*, NOT *unbounded data structures*!
</details>

---

## Part B: Equality, Boxing, Copy & Hashing

### Q4. Predict the Output (`==` vs. `===` & String Pool)
```kotlin
val s1 = "kotlin"
val s2 = "kotlin"
val s3 = buildString { append("kot"); append("lin") }

println(s1 == s3)
println(s1 === s2)
println(s1 === s3)
```

<details>
<summary>Click to reveal answer & reasoning</summary>

```text
true
true
false
```
- `s1 == s3` is **`true`**: identical text content (`"kotlin"`).
- `s1 === s2` is **`true`**: compile-time String literals with the same text are **interned** (shared in the JVM String Pool) so both point to the exact same Heap address!
- `s1 === s3` is **`false`**: `buildString` allocates a brand-new `String` object on the Heap at runtime — different address! *(Another huge reason to ALWAYS use `==`, never `===`, for Strings!)*
</details>

---

### Q5. The Subtle `data class` Shallow Copy Bug
Predict what this prints:
```kotlin
data class Team(val name: String, val members: MutableList<String>)

fun main() {
    val alpha = Team("Alpha", mutableListOf("Asha"))
    val beta = alpha.copy(name = "Beta")
    beta.members.add("Rohan")

    println(alpha.name)
    println(alpha.members)
    println(alpha == beta)
}
```

<details>
<summary>Click to reveal answer & reasoning</summary>

```text
Alpha
[Asha, Rohan]
false
```
- `alpha.name` is `"Alpha"` (Strings are immutable, and `beta` received a new `name` reference `"Beta"`).
- `alpha.members` is **`[Asha, Rohan]`** because `.copy()` made a **shallow copy** — both `alpha.members` and `beta.members` point to the exact same `MutableList` on the Heap!
- `alpha == beta` is `false` because `"Alpha" != "Beta"`.
</details>

---

### Q6. `equals()` & `hashCode()` Contract Detective
Which of the following statements are **TRUE** and which are **FALSE** under the `equals()`/`hashCode()` contract?
1. If `a == b` is `true`, then `a.hashCode() == b.hashCode()` MUST be `true`.
2. If `a.hashCode() == b.hashCode()` is `true`, then `a == b` MUST be `true`.
3. If `a.hashCode() != b.hashCode()`, then `a == b` MUST be `false`.
4. Returning `override fun hashCode(): Int = 42` for *every* object is technically legal (doesn't violate the contract), though terrible for performance.

<details>
<summary>Click to reveal answer & reasoning</summary>

1. **TRUE** — the core contract!
2. **FALSE** — two different objects can legally produce the same hash (**hash collision** — e.g., by the Pigeonhole Principle, there are infinitely many possible `String`s, yet only $2^{32} \approx 4.29$ billion possible `Int` hash codes!).
3. **TRUE** — this is simply the logical **contrapositive** of #1! (If `a == b` implies same hash, then different hash implies `a != b`!)
4. **TRUE!** Returning a constant `42` never breaks correctness (`a == b` → both return `42`), **but** it dumps every single object onto Shelf #42, turning an $O(1)$ `HashMap` into a slow $O(n)$ linear scan! *(Classic interview question — pure mathematical clarity!)*
</details>

---

## Part C: Special Types (`Any`, `Unit`, `Nothing`)

### Q7. Why Does This Compile?
Look at the declared return type (`Int`) of `parseAge`:
```kotlin
fun parseAge(input: String?): Int {
    val text: String = input ?: throw IllegalArgumentException("Input is null")
    return text.toIntOrNull() ?: return -1
}
```
Explain from the **type-system perspective** why BOTH:
1. `input ?: throw ...` has type `String` (not `Any`), and
2. `text.toIntOrNull() ?: return -1` has type `Int`!

<details>
<summary>Click to reveal answer & reasoning</summary>

Both `throw ...` and `return -1` are **jump expressions** that never evaluate to a normal value — so the Kotlin compiler assigns both expressions the bottom type **`Nothing`**!
- In `input ?: throw ...`: the compiler merges the non-null left type (`String`) with the right type (`Nothing`). Since `Nothing` is a subtype of EVERY type (including `String`), the resulting type is cleanly **`String`**!
- In `text.toIntOrNull() ?: return -1`: merging `Int` (left non-null) and `Nothing` (right) yields cleanly **`Int`**!
</details>

---

### Q8. Spot the Difference: `Any`, `Unit`, `Nothing`
Match each type (`Any`, `Any?`, `Unit`, `Nothing`, `Nothing?`) to the exact count of distinct values it can hold:
- A. **0** values
- B. **1** value (only `null`)
- C. **1** value (the singleton `Unit`)
- D. **All** non-null values in Kotlin
- E. **All** values in Kotlin, including `null`

<details>
<summary>Click to reveal answer & reasoning</summary>

- **A (0 values):** `Nothing`
- **B (1 value: `null`):** `Nothing?` (the inferred type of `val x = null`!)
- **C (1 value: `Unit`):** `Unit`
- **D (All non-null values):** `Any`
- **E (All values including `null`):** `Any?`

*(Once you see Kotlin's types as sets of sizes $0, 1, \dots, \infty$, the entire type system looks like clean set theory!)*
</details>
