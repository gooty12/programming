# Master Curriculum: First-Principles Programming with Kotlin

## The 14-Module Dependency & Learning Roadmap

```mermaid
flowchart TD
    subgraph P1["Phase 1: The Machine & Mental Models (Ready!)"]
        M1["01. Silicon to Software"] --> M2["02. Learning Any Language"]
        M2 --> M3["03. Data, Expressions & Null Safety"]
        M3 --> M4["04. Memory, Identity & Special Types"]
    end

    subgraph P2["Phase 2: Building Blocks of Abstraction"]
        M4 --> M5["05. Functions, Closures & Lambdas (Ready!)"]
        M5 --> M6["06. Classes, Objects & Domain Modeling"]
        M6 --> M7["07. Generics & Variance"]
        M7 --> M8["08. Collections, Data Structures & Big-O"]
    end

    subgraph P3["Phase 3: Real-World Systems & Failure"]
        M8 --> M9["09. Error Handling & Failure Modes"]
        M9 --> M10["10. OS Internals, Concurrency & Coroutines"]
        M7 --> M11["11. Annotations, Reflection & Metaprogramming"]
        M3 --> M12["12. Text Processing & Regular Expressions"]
    end

    subgraph P4["Phase 4: Production Craft & Agentic Mastery"]
        M10 --> M13["13. Stdlib, Ecosystem & Reading Real Libraries"]
        M11 --> M13
        M12 --> M13
        M13 --> M14["14. Engineering Taste & Steering AI Agents"]
    end

    style M1 fill:#d1fae5,stroke:#059669,stroke-width:2px,color:#064e3b
    style M2 fill:#d1fae5,stroke:#059669,stroke-width:2px,color:#064e3b
    style M3 fill:#d1fae5,stroke:#059669,stroke-width:2px,color:#064e3b
    style M4 fill:#d1fae5,stroke:#059669,stroke-width:2px,color:#064e3b
    style M5 fill:#d1fae5,stroke:#059669,stroke-width:2px,color:#064e3b
    style M6 fill:#ede9fe,stroke:#7F52FF,color:#1e1b4b
    style M7 fill:#ede9fe,stroke:#7F52FF,color:#1e1b4b
    style M8 fill:#ede9fe,stroke:#7F52FF,color:#1e1b4b
    style M9 fill:#fef3c7,stroke:#d97706,color:#78350f
    style M10 fill:#fef3c7,stroke:#d97706,color:#78350f
    style M11 fill:#fef3c7,stroke:#d97706,color:#78350f
    style M12 fill:#fef3c7,stroke:#d97706,color:#78350f
    style M13 fill:#e0f2fe,stroke:#0284c7,color:#0c4a6e
    style M14 fill:#ffe4e6,stroke:#e11d48,color:#881337
```

---

## Core Design Principles

<div class="grid-2">
  <div class="card card-purple">
    <h4>1. Zero Assumed CS Jargon, Maximum Rigor</h4>
    <p>High analytical ability ≠ prior CS vocabulary. Every new term starts with a plain-English visual mental model <em>before</em> naming it and diving into bytecode/hardware precision.</p>
  </div>
  <div class="card card-amber">
    <h4>2. Self-Discovery from the Compiler's Chair</h4>
    <p>Never memorize arbitrary "rules." Deduce why the language works that way by asking: <em>"If I designed this compiler or runtime, what would break if I allowed that?"</em></p>
  </div>
  <div class="card card-emerald">
    <h4>3. Official Kotlin Docs as Backbone</h4>
    <p>Every module links directly to <a href="https://kotlinlang.org/docs/" target="_blank">kotlinlang.org/docs</a> and unpacks dense official specifications into fun, memorable intuition.</p>
  </div>
  <div class="card card-blue">
    <h4>4. Cross-Language &amp; Agentic-Era Transfer</h4>
    <p>Every concept maps across <span class="badge badge-kt">Kotlin</span> <span class="badge badge-py">Python</span> <span class="badge badge-java">Java</span> <span class="badge badge-c">C/Rust</span> — paired with <strong>Read Real Code</strong> and <strong>Review the AI's PR</strong> challenges.</p>
  </div>
</div>

---

## Full 14-Module Syllabus

### Phase 1: The Machine & Mental Models
- **Module 01 — From Silicon to Software** <span class="badge badge-ok">Ready</span> — [Lesson](modules/01-silicon-to-software/lesson.md)
  - CPU, ALU, registers, cache hierarchy, RAM & memory addressing; ISA, machine code, assembly, Fetch-Decode-Execute; 6-stage compiler pipeline; Native vs. JVM Bytecode + JIT vs. Python Interpreter.
- **Module 02 — How to Learn Any Language (Whirlwind Tour)** <span class="badge badge-ok">Ready</span> — [Lesson](modules/02-learning-a-language/lesson.md)
  - Syntax vs. semantics; the 4 universal axes; Kotlin whirlwind tour (`val`/`var`, types, expressions, control flow, functions, generics); side-by-side Kotlin/Python/Java program; 3-Pass Code Reading.
- **Module 03 — Built-in Data Types, Operators, Strings & Null Safety** <span class="badge badge-ok">Ready</span> — [Lesson](modules/03-data-expressions-null-safety/lesson.md)
  - Binary integers & overflow, IEEE-754 floating-point traps (`0.1 + 0.2`), explicit conversions; short-circuit booleans; Unicode, UTF-8 vs. UTF-16, immutable Strings & `StringBuilder`; `Array<T>` vs. `IntArray` vs. `List`; expression control flow & ranges; compile-time Null Safety & smart casts.
- **Module 04 — Memory, Identity, Lifecycle & Special Types** <span class="badge badge-ok">Ready</span> — [Lesson](modules/04-memory-identity-special-types/lesson.md)
  - 4-zone program RAM map (Code, Static, Stack, Heap); values vs. references; pass-by-value of references; scope & lifetime; GC vs. refcounting vs. manual/ownership; JVM `-128..127` boxing cache; `==` vs. `===`; shallow vs. deep copy; `equals()`/`hashCode()` contract; `Any`, `Unit`, `Nothing`.

### Phase 2: Building Blocks of Abstraction
- **Module 05 — Functions: Decomposition, Closures & Lambdas** <span class="badge badge-ok">Ready</span> — [Lesson](modules/05-functions-closures-lambdas/lesson.md)
  - Pure vs. impure functions; default & named arguments (ambiguity puzzle!); `vararg` & spread; extension functions; first-class function types, higher-order functions & lambdas; closures & heap capture (`Ref.IntRef`); scope functions (`let`/`run`/`with`/`apply`/`also`) 2×2 matrix; `inline`/`noinline`/`crossinline` & non-local returns; recursion & `tailrec`.
- **Module 06 — Classes, Objects & Domain Modeling (OOP with Taste)** <span class="badge badge-kt">Up Next</span>
  - Encapsulation & invariants; constructors & `init`; properties, backing fields, `lateinit` vs. `by lazy`; `data class`, `value class`, `object`, `companion object`; inheritance, polymorphism, vtables, `final` by default; Composition over Inheritance & delegation (`by`); `enum` & `sealed` state machines.
- **Module 07 — Generics & Type-System Mastery** <span class="badge badge-kt">Planned</span>
  - Type safety without duplication; upper bounds & `where`; JVM type erasure & `inline` + `reified`; Variance (`out`, `in`, invariance) derived from the compiler's chair; star projections.
- **Module 08 — Collections, Data Structures & Performance Intuition** <span class="badge badge-kt">Planned</span>
  - Read-only vs. mutable views; Big-O & memory layout of `ArrayList`, `ArrayDeque`, `LinkedList`, `HashMap`, `LinkedHashMap`, `TreeMap`; functional pipelines; eager `Iterable` vs. lazy `Sequence`.

### Phase 3: Real-World Systems & Failure
- **Module 09 — Error Handling, Failure Modes & Defensive Design** <span class="badge badge-warn">Planned</span>
  - Stack unwinding, `try`/`catch`/`finally` as expressions, `.use {}`; checked vs. unchecked exceptions; exceptions vs. nullables vs. `Result<T>` vs. sealed domain errors; `require`/`check`/`error`.
- **Module 10 — OS Internals, Concurrency & Asynchronous Programming** <span class="badge badge-warn">Planned</span>
  - Processes vs. threads, scheduling, race conditions, deadlocks, locks & atomics; Kotlin Coroutines (CPS state machines!), `suspend`, `launch`/`async`, `Dispatchers`, structured concurrency, `Channel` & `Flow`; vs. Python `asyncio`/GIL & Java Virtual Threads.
- **Module 11 — Annotations, Reflection & Metaprogramming** <span class="badge badge-warn">Planned</span>
  - Declarative metadata, `@Target`/`@Retention`; demystifying framework magic via Runtime Reflection, Compile-Time Code Gen (KSP), and Compiler Plugins.
- **Module 12 — Text Processing & Regular Expressions** <span class="badge badge-warn">Planned</span>
  - Strings vs. Regex vs. real parsers; NFA/DFA & backtracking intuition; Kotlin `Regex` API; Catastrophic Backtracking (ReDoS).

### Phase 4: Production Craft & Agentic Mastery
- **Module 13 — Standard Library, Ecosystem & Reading Real Libraries** <span class="badge badge-c">Planned</span>
  - `kotlin.time` & `java.time`, `java.nio.file`, `kotlinx.serialization`, HTTP/Ktor, structured logging, Gradle KTS, type-safe DSL builders, guided reading of real open-source Kotlin codebases.
- **Module 14 — Software Craft, Architecture & Steering AI Agents** <span class="badge badge-c">Planned</span>
  - Cohesion/coupling, Functional Core / Imperative Shell, explicit DI, tests as executable specs, scientific debugging, and the Agentic Engineer's PR review playbook.
