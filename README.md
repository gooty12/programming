# First-Principles Programming with Kotlin

<div class="callout callout-hook">
  <div class="callout-title">North Star — Engineering Mastery in the Agentic Era</div>
  AI coding agents can generate syntax in seconds — <strong>they cannot supply engineering taste, deep debugging intuition, or architectural judgment</strong>. This course rebuilds programming from silicon up to production craft so you can steer AI models decisively, read unfamiliar codebases effortlessly, and transfer every mental model across <span class="badge badge-kt">Kotlin</span> <span class="badge badge-py">Python</span> <span class="badge badge-java">Java</span> and <span class="badge badge-c">C / Rust</span>.
</div>

---

## The Addictive 5-Step Learning Loop

Every module follows the same active discovery cycle — never passive memorization:

```mermaid
flowchart LR
    S1["1. The Hook<br/>Feel the Pain First"] --> S2["2. Compiler Hat<br/>Deduce the Design"]
    S2 --> S3["3. Visual Intuition<br/>Then Under the Hood"]
    S3 --> S4["4. Closed-Book Quiz<br/>Test Mental Models"]
    S4 --> S5["5. Build & Review<br/>Audit an AI's PR"]

    style S1 fill:#ede9fe,stroke:#7F52FF,stroke-width:2px,color:#1e1b4b
    style S2 fill:#fef3c7,stroke:#d97706,stroke-width:2px,color:#78350f
    style S3 fill:#d1fae5,stroke:#059669,stroke-width:2px,color:#064e3b
    style S4 fill:#e0f2fe,stroke:#0284c7,stroke-width:2px,color:#0c4a6e
    style S5 fill:#ffe4e6,stroke:#e11d48,stroke-width:2px,color:#881337
```

---

## How to Study with Antigravity / an AI Tutor

This course assumes you have **Antigravity (or an LLM)** open beside you as an interactive Socratic mentor — *not* an answer dispenser.

<div class="callout callout-tutor">
  <div class="callout-title">Copy-Paste Socratic Tutor Prompt</div>
  Paste this at the start of any study session to turn your AI assistant into a first-principles mentor:
</div>

```text
I am studying Module [X] from this repository (file: modules/0X-.../lesson.md).
Act as my Socratic Computer Science mentor:
1. Never give away answers to puzzles or quiz questions right away — guide me with hints from the compiler's, runtime's, or CPU's perspective so I can deduce the design choice myself.
2. Assume I am analytically strong (engineering background), so don't water down the logic — but never assume I already know CS jargon; always explain new terminology in plain English before diving into formal nuances.
3. Connect Kotlin concepts to Python/Java when it sharpens my mental model.
4. When I ask you to review my assignment code, critique both correctness AND engineering taste (readability, edge cases, mutability, performance).
```

---

## Running Code (Zero-Friction Setup)

<div class="grid-2">
  <div class="card card-purple">
    <h4><span class="badge badge-kt">Kotlin</span> Instant Browser Playground</h4>
    <p>Paste any <code>.kt</code> file into <a href="https://play.kotlinlang.org/" target="_blank">play.kotlinlang.org</a> and press <strong>Run</strong> — zero local setup required.</p>
  </div>
  <div class="card card-blue">
    <h4><span class="badge badge-kt">IntelliJ IDEA</span> Local Bytecode X-Ray</h4>
    <p>Install free IntelliJ IDEA Community Edition. Use <strong>Tools → Kotlin → Show Kotlin Bytecode → Decompile</strong> to see exactly what the compiler emits!</p>
  </div>
</div>

Python comparison labs run directly from your terminal: `python3 path/to/file.py` (and `python3 -m dis` to inspect Python VM bytecode!).

---

## Modules Available Now

| # | Module | Core Mystery You Solve | Jump Right In |
| :---: | :--- | :--- | :--- |
| **01** | **From Silicon to Software** | *How does text turn into electricity inside a CPU?* | [Lesson](modules/01-silicon-to-software/lesson.md) · [Quiz](modules/01-silicon-to-software/quiz.md) · [Assignment](modules/01-silicon-to-software/assignment.md) |
| **02** | **How to Learn Any Language** | *How do senior engineers decode a new language in a weekend?* | [Lesson](modules/02-learning-a-language/lesson.md) · [Quiz](modules/02-learning-a-language/quiz.md) · [Assignment](modules/02-learning-a-language/assignment.md) |
| **03** | **Data, Expressions & Null Safety** | *Why is `0.1 + 0.2 != 0.3`, and how does a compiler abolish NPEs?* | [Lesson](modules/03-data-expressions-null-safety/lesson.md) · [Quiz](modules/03-data-expressions-null-safety/quiz.md) · [Assignment](modules/03-data-expressions-null-safety/assignment.md) |
| **04** | **Memory, Identity & Special Types** | *Where do values live in RAM, and what does "equal" truly mean?* | [Lesson](modules/04-memory-identity-special-types/lesson.md) · [Quiz](modules/04-memory-identity-special-types/quiz.md) · [Assignment](modules/04-memory-identity-special-types/assignment.md) |
| **05** | **Functions, Closures & Lambdas** | *How does behavior become data — at zero runtime cost?* | [Lesson](modules/05-functions-closures-lambdas/lesson.md) · [Quiz](modules/05-functions-closures-lambdas/quiz.md) · [Assignment](modules/05-functions-closures-lambdas/assignment.md) |

Explore the full 14-module visual map in **[Master Curriculum](CURRICULUM.md)**.
