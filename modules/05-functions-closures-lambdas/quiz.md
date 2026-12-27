# Module 05 Quiz: Functions, Closures, Scope Functions & Inline

> **Rule:** Think like the Kotlin compiler before expanding any answer!

---

## Part A: Compiler Hat — Arguments, Extensions & Closures

### Q1. Default & Named Arguments — Will It Compile?
Given:
```kotlin
fun sendAlert(
    level: String = "INFO",
    message: String,
    retries: Int = 3
) { /* ... */ }
```
Which of the following calls **compile**, and which **fail**?
1. `sendAlert("Sensor overheat")`
2. `sendAlert(message = "Sensor overheat")`
3. `sendAlert("WARN", "Sensor overheat")`
4. `sendAlert(retries = 5, message = "Sensor overheat")`
5. `sendAlert(message = "Sensor overheat", 5)`

<details>
<summary>Click to reveal answer & reasoning</summary>

1. **FAILS!** Positional argument `"Sensor overheat"` fills parameter 1 (`level`), leaving required `message` missing!
2. **COMPILES!** Named `message` unambiguously lets `level` and `retries` take their defaults.
3. **COMPILES!** Both `level` and `message` supplied positionally in order; `retries` defaults to `3`.
4. **COMPILES!** When all arguments are named, they may appear in **any order**!
5. **FAILS!** Once you put a named argument out of its original position (`message` is param #2, not #1), Kotlin cannot positionally match a trailing unnamed `5`! Fix: `sendAlert(message = "Sensor overheat", retries = 5)`.
</details>

---

### Q2. Extension Functions & Private Fields
Suppose `class BankAccount(private var balancePaise: Long)` lives in a library.
You write an extension function in your own file:
```kotlin
fun BankAccount.stealAll(): Long {
    val stolen = this.balancePaise
    this.balancePaise = 0
    return stolen
}
```
Does this compile? Explain **why** from how extension functions compile under the hood!

<details>
<summary>Click to reveal answer & reasoning</summary>

**NO — Compile Error (`Cannot access 'balancePaise': it is private in 'BankAccount'`)!**
An extension function does NOT actually inject code inside `BankAccount`! Under the hood, the compiler turns `BankAccount.stealAll()` into an external static helper `stealAll(BankAccount $this)` outside the class — so it respects normal encapsulation and can ONLY access `public` (or same-module `internal`) members of `BankAccount`!
</details>

---

### Q3. Closures: Shared vs. Separate Captured State
Predict the exact output:
```kotlin
fun makeAccumulator(initial: Int): Pair<() -> Int, (Int) -> Unit> {
    var total = initial
    val read: () -> Int = { total }
    val add: (Int) -> Unit = { delta -> total += delta }
    return read to add
}

fun main() {
    val (readA, addA) = makeAccumulator(10)
    val (readB, addB) = makeAccumulator(100)

    addA(5)
    addA(20)
    addB(1)

    println("A=${readA()}, B=${readB()}")
}
```

<details>
<summary>Click to reveal answer & reasoning</summary>

Prints: **`A=35, B=101`**!
- Inside the FIRST call `makeAccumulator(10)`, both lambdas `readA` and `addA` capture a reference to the **same** Heap box `Ref.IntRef(element = 10)`. So mutations via `addA` are immediately seen by `readA` (`10 + 5 + 20 = 35`)!
- The SECOND call `makeAccumulator(100)` creates a **completely separate** Heap box `Ref.IntRef(element = 100)` shared only by `readB` and `addB` (`100 + 1 = 101`).
</details>

---

## Part B: Scope Functions & Taste

### Q4. Predict the Return Value of Scope Functions
What are the types and values of `r1`, `r2`, `r3`, and `r4`?
```kotlin
val list = mutableListOf(1, 2)

val r1 = list.apply { add(3) }
val r2 = list.also { it.add(4) }
val r3 = list.let { it.size }
val r4 = list.run {
    add(5)
    "Final size is $size"
}
```

<details>
<summary>Click to reveal answer & reasoning</summary>

- `r1`: **`MutableList<Int>`** → `[1, 2, 3, 4, 5]` (actually the exact same `list` object — `apply` returns the context object!)
- `r2`: **`MutableList<Int>`** → same `list` object (`also` returns the context object!)
- `r3`: **`Int`** → `4` (at that moment, `list` has `[1, 2, 3, 4]`, and `let` returns the lambda result!)
- `r4`: **`String`** → `"Final size is 5"` (`run` uses `this`, mutates `list` to 5 items, and returns the lambda's last expression!)

*(Notice `r1 === list` and `r2 === list` are BOTH `true`!)*
</details>

---

### Q5. Choosing the Right Scope Function (Taste Check)
Pick the most idiomatic scope function (`let`, `apply`, `also`, `with`, or **none**) for each scenario:
1. You have `val rawEmail: String?` and want to normalize & send a verification email *only if it's non-null*.
2. You construct a `StringBuilder()` and want to call `append(...)` 5 times on it and return the built `String`.
3. You have a pipeline `val total = computeTotal(items)` and want to log `println("Debug total: $it")` without breaking the expression or changing its value.
4. You just want to compute `val x = a + b` and `val y = x * 2`.

<details>
<summary>Click to reveal answer & reasoning</summary>

1. **`?.let`**: `rawEmail?.let { sendVerification(it.trim().lowercase()) }`
2. **`with` or `run`** (returns lambda result `toString()`, using `this` for `append`): `with(StringBuilder()) { append(...); toString() }` *(or even better, Kotlin stdlib's `buildString { append(...) }`!)*
3. **`also`**: `val total = computeTotal(items).also { println("Debug total: $it") }`
4. **NONE!** Don't wrap trivial sequential `val`s in `let`/`run` — plain local variables are infinitely cleaner!
</details>

---

## Part C: `inline`, Non-Local Returns & `tailrec`

### Q6. Bare `return` vs. Labeled `return@forEach`
Predict the exact output of BOTH functions:
```kotlin
fun versionA() {
    listOf(1, 2, 3, 4).forEach { n ->
        if (n == 3) return
        print("$n ")
    }
    println("DONE-A")
}

fun versionB() {
    listOf(1, 2, 3, 4).forEach { n ->
        if (n == 3) return@forEach
        print("$n ")
    }
    println("DONE-B")
}
```

<details>
<summary>Click to reveal answer & reasoning</summary>

- **`versionA()` prints:** `1 2 ` *(and NEVER prints `DONE-A`!)*
  - Because `forEach` is **`inline`**, the bare `return` performs a **non-local return**, exiting `versionA()` immediately!
- **`versionB()` prints:** `1 2 4 DONE-B`
  - `return@forEach` returns *only* from that single lambda invocation (behaving like `continue` in a `for` loop!), so `4` still runs and `DONE-B` still prints!
</details>

---

### Q7. Why Does `noinline` Exist?
Why does this code **fail to compile**, and what single keyword fixes it?
```kotlin
inline fun registerHandler(onStart: () -> Unit, onFinish: () -> Unit): () -> Unit {
    onStart()
    return onFinish   // COMPILE ERROR!
}
```

<details>
<summary>Click to reveal answer & reasoning</summary>

Because `registerHandler` is `inline`, the compiler tries to **paste** both `onStart` and `onFinish` directly at the call site without creating function objects.
**You cannot `return` pasted bytecode as a runtime `() -> Unit` object value!**

**The 1-word fix:** Mark `onFinish` as **`noinline`**:
```kotlin
inline fun registerHandler(onStart: () -> Unit, noinline onFinish: () -> Unit): () -> Unit
```
Now `onStart` is still zero-cost inlined, while `onFinish` remains a real function object that can be returned!
</details>

---

### Q8. Is This Truly Tail-Recursive?
Which of these two factorial functions qualifies for Kotlin's `tailrec` optimization, and why does the other fail?

```kotlin
// Candidate 1
tailrec fun factA(n: Long): Long =
    if (n <= 1L) 1L else n * factA(n - 1L)

// Candidate 2
tailrec fun factB(n: Long, acc: Long = 1L): Long =
    if (n <= 1L) acc else factB(n - 1L, acc * n)
```

<details>
<summary>Click to reveal answer & reasoning</summary>

- **Candidate 1 (`factA`) FAILS** tail-call optimization (the compiler emits a warning: *"A function is marked as tail-recursive but no tail calls are found"*!). Why? After `factA(n - 1L)` returns, the current Stack Frame STILL has to multiply the returned value by `n`! So the recursive call is **not** the last operation.
- **Candidate 2 (`factB`) SUCCEEDS!** The multiplication `acc * n` happens *before* calling `factB(...)`. Nothing remains to do after the recursive call returns, so the compiler rewrites `factB` into an $O(1)$-stack `while` loop!
</details>
