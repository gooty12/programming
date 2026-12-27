# Module 01 Quiz: From Silicon to Software

> **How to take this quiz:** Answer every question *in your head or on paper first* before expanding the answer. If you get one wrong — or got it right for a fuzzy reason — discuss it with your AI tutor until the *why* feels completely obvious!

---

## Part A: Put on Your Hardware & Compiler Hat

### Q1. Registers vs. RAM
If CPU registers are ~300× faster than RAM, why don't chip makers simply put 16 gigabytes of registers inside the CPU and eliminate RAM altogether?

<details>
<summary>Click to reveal answer & reasoning</summary>

Three physical/engineering constraints (classic engineering trade-offs!):
1. **Silicon area & cost:** Registers are built from multi-transistor flip-flop circuits (SRAM-like logic) that take far more chip area and power per bit than DRAM (1 transistor + 1 capacitor per bit).
2. **Speed of light & wire distance:** Signals must travel across silicon within a single clock cycle (~0.3 nanoseconds at 3 GHz — light itself only travels ~9 cm in 0.3 ns!). Bigger memory physically means longer wires, which forces slower access times.
3. **Instruction encoding size:** With 32 registers, naming a register inside a machine instruction takes only 5 bits ($2^5 = 32$). Addressing 16 billion registers would require 34 bits *per operand*, making instructions huge.

That's why computers use a **memory hierarchy** (tiny ultra-fast registers → caches → large RAM → massive SSD).
</details>

---

### Q2. The Meaning of Bytes
Suppose an engineer opens a raw RAM dump and sees the 4 bytes `00 00 00 41` (hex). Can you tell with 100% certainty whether those 4 bytes represent the integer `65`, a floating-point number, a string, or a machine instruction? Why or why not?

<details>
<summary>Click to reveal answer & reasoning</summary>

**No!** RAM only stores raw bits without type tags. The interpretation depends entirely on which instructions the program executes on that memory address (e.g., an integer `ADD`, a float `FADD`, a text printer, or the CPU fetching it via the Program Counter). Types are enforced by the compiler (in static languages like Kotlin/C) or tracked inside wrapper objects in software (in dynamic languages like Python).
</details>

---

### Q3. Why Compiler Stages Happen in Order
Why does a compiler perform **Parsing (building the AST)** *before* **Type Checking**, and **Type Checking** *before* **Code Generation**? What would go wrong if you reversed those steps?

<details>
<summary>Click to reveal answer & reasoning</summary>

- **Parsing before Type Checking:** You can't know the type of `a + b * c` until you know the grouping (`a + (b * c)` vs `(a + b) * c`) — maybe `b * c` produces a `Double`, which changes what `+` means! The AST establishes structure first.
- **Type Checking before Code Generation:** In JVM bytecode (and native assembly), the actual instructions depend on the types (`iadd` for 32-bit `Int`, `ladd` for 64-bit `Long`, `dadd` for `Double`, or calling a custom `.plus()` method for a class). You literally cannot pick the right machine instruction until you know every expression's type — and if there's a type error, there's no valid machine code to emit anyway!
</details>

---

### Q4. Constant Folding & Side Effects
Suppose a Kotlin programmer writes:
```kotlin
fun getZero(): Int {
    println("Launching missile!")
    return 0
}
val result = getZero() * 0
```
Can an optimizing compiler replace `val result = getZero() * 0` with `val result = 0` and delete the call to `getZero()`? Why or why not?

<details>
<summary>Click to reveal answer & reasoning</summary>

**No!** The golden rule of compiler optimization is the **"as-if" rule**: an optimization may speed up code ONLY if it preserves the program's **observable behavior**. Calling `getZero()` has a **side effect** (`println("Launching missile!")` writes to standard output). Skipping that call changes what the program visibly does! The compiler can only eliminate expressions it can *prove* have no observable side effects.
</details>

---

## Part B: Execution Models & Bytecode Intuition

### Q5. The JVM Warm-Up Mystery
Your teammate benchmarks a Kotlin function once, sees it took **18 ms**, and panics: *"Kotlin is slower than C!"* Then you run the exact same function in a loop 10 times: Run 1 takes 18 ms, Run 2 takes 6 ms, and Runs 3–10 each take **1.2 ms**.

Explain cleanly *what happened inside the JVM* between Run 1 and Run 3.

<details>
<summary>Click to reveal answer & reasoning</summary>

1. On **Run 1**, the JVM loads the `.class` bytecode and initially executes it through the **bytecode interpreter** (plus class-loading overhead).
2. As the loop runs thousands of iterations, the JVM's profiler flags the function as **"hot"**.
3. The **JIT (Just-In-Time) compiler** compiles that hot bytecode straight into native CPU machine code tailored to the exact processor, unrolling loops and keeping variables in CPU registers.
4. By **Run 3**, the function is executing pure optimized native machine code!

*(Production lesson: Never trust a single-run cold benchmark on the JVM!)*
</details>

---

### Q6. Python vs. NumPy
Explain to a non-CS engineer why summing 10 million numbers with a Python `for` loop takes ~500 ms, while calling `numpy.sum(arr)` *from the exact same Python script* takes ~5 ms.

<details>
<summary>Click to reveal answer & reasoning</summary>

- In a **Python `for` loop**, the CPython interpreter executes bytecode instructions for each of the 10 million steps, checking runtime types, unboxing heap-allocated `int` objects, allocating new `int` objects, and updating reference counts 10 million times.
- In **`numpy.sum(arr)`**, Python crosses into **pre-compiled native C machine code once**. Inside C, the array is a flat contiguous block of raw 64-bit numbers in RAM (no Python object wrappers!), and the CPU sums them tightly in registers (even using SIMD vector instructions that add 4–8 numbers in a single clock cycle!).
</details>

---

### Q7. Reading Real JVM Bytecode
Look at this short JVM bytecode for a Kotlin function `mystery(a: Int, b: Int): Int` (local slot `0` is `a`, local slot `1` is `b`):

```text
0: iload_0
1: iload_1
2: imul
3: iconst_2
4: iadd
5: ireturn
```

What Kotlin expression did the programmer write?

<details>
<summary>Click to reveal answer & reasoning</summary>

```kotlin
fun mystery(a: Int, b: Int): Int = a * b + 2
```
Trace of the JVM operand stack step-by-step:
- `iload_0` → stack: `[a]`
- `iload_1` → stack: `[a, b]`
- `imul` → pops `a` and `b`, multiplies them → stack: `[a * b]`
- `iconst_2` → stack: `[a * b, 2]`
- `iadd` → pops `a * b` and `2`, adds them → stack: `[a * b + 2]`
- `ireturn` → returns top of stack as an `Int`!
</details>

---

### Q8. Compiler Error vs. Runtime Error
Classify each of the following mistakes in Kotlin as caught at **Compile Time** (before the program ever runs) or **Runtime** (only when the program actually executes):

1. Missing a closing parenthesis `)` in `println("Hi"`
2. Adding an `Int` to a `Boolean`: `val x = 5 + true`
3. Dividing by a variable `n` whose value came from user input and happens to be `0`: `val y = 100 / n`
4. Referring to a misspelled variable name `pricce` instead of `price`
5. Trying to open a file `"report.csv"` that was deleted from disk five seconds ago

<details>
<summary>Click to reveal answer & reasoning</summary>

1. **Compile Time** (Stage 2: Parsing — syntax error)
2. **Compile Time** (Stage 3: Semantic/Type Checking — `+` is not defined for `(Int, Boolean)`)
3. **Runtime** (The compiler can't know what a user will type tomorrow! Throws `ArithmeticException: / by zero` when executed with `n = 0`)
4. **Compile Time** (Stage 3: Semantic Analysis — unresolved reference `pricce`)
5. **Runtime** (External world / filesystem state isn't known at compile time! Throws `FileNotFoundException` at runtime)

**Rule of thumb:** The compiler can catch everything determinable purely from the *code itself*; anything depending on *external inputs, disk, network, or runtime data* happens at runtime.
</details>
