# Module 01 Assignment: Hands-On Under the Hood

> **Goal:** Make the invisible machinery of computers *concrete* by tracing a CPU by hand, inspecting real bytecode, running a JIT warm-up experiment, and critiquing an AI's technical recommendation.

---

## Task 1: Be the CPU (Paper-and-Pencil Trace)

Imagine a tiny toy CPU with:
- Three registers: `R1`, `R2`, `R3`
- A Program Counter `PC` (starting at instruction `0`)
- RAM addresses holding: `[100] = 3`, `[104] = 1`, `[108] = 1`

Trace this assembly program **instruction by instruction**, writing down the values of `PC`, `R1`, `R2`, `R3` after each step until `HALT`:

```asm
0: LOAD  R1, [100]      ; R1 = RAM[100]  (counter n)
1: LOAD  R2, [104]      ; R2 = RAM[104]  (running result)
2: LOAD  R3, [108]      ; R3 = RAM[108]  (constant 1)
3: JZ    R1, 7          ; If R1 == 0, jump PC to instruction 7
4: MUL   R2, R1         ; R2 = R2 * R1
5: SUB   R1, R3         ; R1 = R1 - R3
6: JMP   3              ; Jump PC unconditionally back to instruction 3
7: STORE [112], R2      ; RAM[112] = R2
8: HALT                 ; Stop execution
```

**Deliverables:**
1. What final number is stored at `RAM[112]`?
2. In plain English, what mathematical function does this 9-line assembly program compute for any positive integer stored at `[100]`?
3. What happens if `[100]` starts at `0`? What happens if `[100]` starts at `-1`?! *(Aha — spot a classic low-level bug!)*

---

## Task 2: Bytecode Detective (Python + Kotlin)

### Part A — Inspect Your Own Python Function
1. Run the provided script:
   ```bash
   python3 modules/01-silicon-to-software/examples/sum_loop.py
   ```
2. Write a short Python file (or test interactively in `python3`) with two functions:
   - `def calc_a(x): return x * 2 + 10`
   - `def calc_b(): return 5 * 2 + 10`
3. Disassemble both with `import dis; dis.dis(calc_a)` and `dis.dis(calc_b)`.
4. **Question:** How many bytecode instructions does `calc_b` take compared to `calc_a`, and why?

### Part B — Watch the JVM JIT Warm Up
1. Open [Kotlin Playground](https://play.kotlinlang.org/) (or IntelliJ IDEA) and paste `modules/01-silicon-to-software/examples/sum_loop.kt`.
2. Run it and record the times for Run 1 through Run 5.
3. Compare Kotlin's Run 5 time against Python's time from Part A for the exact same `n = 2_000_000`!
4. **Bonus (if using IntelliJ IDEA):** Click **Tools → Kotlin → Show Kotlin Bytecode** on `secondsPerDay()` and verify that `24` and `60` were folded into `86400` (`ldc 86400`).

---

## Task 3: Draw the Compiler's Tree (AST)

Draw (on paper or in text/ASCII) the **Abstract Syntax Tree (AST)** that a parser produces for:
```kotlin
val finalPrice = basePrice - discount * 0.1 + shipping
```
1. Which operation is at the **bottom** (evaluated first)?
2. Which operation is at the **top** of the right-hand side (evaluated last)?
3. How does the tree change if you add parentheses: `(basePrice - discount) * (0.1 + shipping)`?

---

## Task 4: Review the AI's Design Advice (Agentic-Era Challenge)

A junior engineer asked an AI coding assistant:
> *"We have a backend service that processes 5 million sensor readings per minute in a tight math loop. Should we write the core computation engine in pure Python or Kotlin/JVM? Also, our teammate wants to ship the compiled Kotlin `.jar` from her MacBook (Apple Silicon ARM) onto our Linux Intel x86 servers — will that break?"*

Here is the **AI's response** — it sounds smooth and confident, **but it contains 4 subtle technical errors or half-truths**. Find all 4, explain why each one is wrong from first principles, and write a crisp, accurate response yourself!

> **AI's Response:**
> *"1. Pure Python and Kotlin/JVM will have roughly the same speed for a 5-million-iteration math loop because both compile down to bytecode and run on a virtual machine.*
> *2. Even better, Kotlin compiles directly to native CPU registers during `kotlinc`, so there is never any warm-up latency when a Kotlin/JVM server boots up.*
> *3. Unfortunately, you CANNOT deploy a `.jar` built on an Apple Silicon Mac onto an Intel x86 Linux server, because ARM and x86 have incompatible Instruction Set Architectures (ISAs).*
> *4. Finally, since Python is dynamically typed, Python skips the parsing stage completely and executes source code characters directly from RAM."*

---

## How to Check Your Work with Your AI Tutor
Once you have written your own answers to Tasks 1–4, ask Antigravity:
> *"Grade my answers to Module 01 Assignment Tasks 1–4. Don't rewrite my answers first — tell me which parts are spot-on and nudge me on anything I missed or glossed over."*
