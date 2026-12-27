# Module 03: Built-in Data Types, Operators, Strings, Arrays & Null Safety

<div class="callout callout-hook">
  <div class="callout-title">The Hook — Three Real Bugs That Cost Billions</div>
  <ol style="margin:0.35rem 0 0 1.1rem;">
    <li>In 1996, Europe's <strong>Ariane 5 rocket</strong> exploded 37 seconds after launch (&#36;370M lost) because a 64-bit decimal overflowed when stuffed into a 16-bit integer.</li>
    <li>Ask Kotlin, Python, Java, or JavaScript: <em>Does <code>0.1 + 0.2 == 0.3</code>?</em> Every single one answers <strong><code>false</code></strong>!</li>
    <li>Tony Hoare, inventor of <code>null</code> (1965), publicly apologized for his <strong>"Billion-Dollar Mistake."</strong></li>
  </ol>
  None of these are "weird quirks to memorize" — every single one becomes visually obvious once you see how built-in types live in bits and memory!
</div>

---

## Official Kotlin Docs Companion

Keep these official pages from [kotlinlang.org/docs](https://kotlinlang.org/docs/) alongside you:
- [Numbers](https://kotlinlang.org/docs/numbers.html) & [Unsigned integer types](https://kotlinlang.org/docs/unsigned-integer-types.html)
- [Booleans](https://kotlinlang.org/docs/booleans.html), [Characters](https://kotlinlang.org/docs/characters.html), [Strings](https://kotlinlang.org/docs/strings.html)
- [Arrays](https://kotlinlang.org/docs/arrays.html)
- [Control flow](https://kotlinlang.org/docs/control-flow.html), [Ranges and progressions](https://kotlinlang.org/docs/ranges.html), [Returns and jumps](https://kotlinlang.org/docs/returns.html)
- [Null safety](https://kotlinlang.org/docs/null-safety.html) & [Type checks and casts](https://kotlinlang.org/docs/typecasts.html)

---

## 1. Numbers in Silicon: Fixed Boxes, Overflow & Floating-Point Reality

In pure mathematics, numbers are infinite. Inside a computer, every number must fit inside a **fixed-size box of bits**.

### Integer Types & The Odometer Wrap-Around (Overflow)

| Type | Box Size | Range | Typical Use |
| :--- | :--- | :--- | :--- |
| `Byte` | 8 bits (1 byte) | $-128$ to $127$ | Raw binary files, network bytes |
| `Short` | 16 bits (2 bytes) | $-32,768$ to $32,767$ | Audio samples, legacy protocols |
| `Int` | 32 bits (4 bytes) | $\approx \pm 2.14 \times 10^9$ | **Default** for whole numbers (`val x = 42`) |
| `Long` | 64 bits (8 bytes) | $\approx \pm 9.22 \times 10^{18}$ | Timestamps, large counters, exact money in paise (`42L`) |

*(Kotlin also offers **unsigned** integers — `UByte`, `UInt`, `ULong` like `255u` — trading negative numbers for 2× positive range.)*

<div class="visual-box">
<svg viewBox="0 0 780 230" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Integer box sizes and Two's Complement circular overflow dial">
  <defs>
    <marker id="arr-ovf" viewBox="0 0 10 10" refX="8" refY="5" markerWidth="6" markerHeight="6" orient="auto">
      <path d="M 0 1 L 10 5 L 0 9 z" fill="#e11d48"/>
    </marker>
  </defs>
  <!-- Left: Relative Box Sizes -->
  <text x="190" y="22" text-anchor="middle" font-family="system-ui, sans-serif" font-size="13" font-weight="800" fill="#1e1b4b">Fixed Bit-Box Widths in RAM</text>
  <text x="24" y="57" font-family="ui-monospace, monospace" font-size="12" font-weight="700" fill="#475569">Byte</text>
  <rect x="82" y="40" width="38" height="24" rx="5" fill="#e0f2fe" stroke="#0284c7" stroke-width="1.8"/>
  <text x="128" y="57" font-family="system-ui, sans-serif" font-size="11" fill="#0369a1">8 bits (1 B)</text>
  <text x="24" y="97" font-family="ui-monospace, monospace" font-size="12" font-weight="700" fill="#475569">Short</text>
  <rect x="82" y="80" width="76" height="24" rx="5" fill="#d1fae5" stroke="#059669" stroke-width="1.8"/>
  <text x="166" y="97" font-family="system-ui, sans-serif" font-size="11" fill="#047857">16 bits (2 B)</text>
  <text x="24" y="137" font-family="ui-monospace, monospace" font-size="12" font-weight="700" fill="#5b21b6">Int ★</text>
  <rect x="82" y="120" width="152" height="24" rx="5" fill="#ede9fe" stroke="#7F52FF" stroke-width="2"/>
  <text x="242" y="137" font-family="system-ui, sans-serif" font-size="11" font-weight="700" fill="#5b21b6">32 bits (4 B)</text>
  <text x="24" y="177" font-family="ui-monospace, monospace" font-size="12" font-weight="700" fill="#92400e">Long</text>
  <rect x="82" y="160" width="280" height="24" rx="5" fill="#fef3c7" stroke="#d97706" stroke-width="2"/>
  <text x="222" y="176" text-anchor="middle" font-family="system-ui, sans-serif" font-size="11" font-weight="700" fill="#92400e">64 bits (8 Bytes)</text>
  <text x="190" y="210" text-anchor="middle" font-family="system-ui, sans-serif" font-size="10.5" fill="#64748b">YouTube had to upgrade views from Int → Long after Gangnam Style!</text>
  <!-- Divider -->
  <line x1="392" y1="16" x2="392" y2="216" stroke="#e2e8f0" stroke-width="1.5"/>
  <!-- Right: Circular Two's Complement Odometer -->
  <text x="586" y="22" text-anchor="middle" font-family="system-ui, sans-serif" font-size="13" font-weight="800" fill="#9f1239">Two's Complement Odometer Wrap</text>
  <circle cx="586" cy="126" r="74" fill="#f8fafc" stroke="#cbd5e1" stroke-width="10"/>
  <!-- Positive half arc (right) -->
  <path d="M 586 52 A 74 74 0 0 1 586 200" fill="none" stroke="#10b981" stroke-width="10"/>
  <!-- Negative half arc (left) -->
  <path d="M 586 200 A 74 74 0 0 1 586 52" fill="none" stroke="#f59e0b" stroke-width="10"/>
  <!-- Top = 0 -->
  <circle cx="586" cy="52" r="6" fill="#1e293b"/>
  <text x="586" y="41" text-anchor="middle" font-family="ui-monospace, monospace" font-size="12" font-weight="800" fill="#1e293b">0</text>
  <!-- Bottom seam (Overflow!) -->
  <line x1="586" y1="186" x2="586" y2="212" stroke="#e11d48" stroke-width="3"/>
  <path d="M 612 198 Q 586 222 560 198" fill="none" stroke="#e11d48" stroke-width="2.5" marker-end="url(#arr-ovf)"/>
  <text x="678" y="122" font-family="system-ui, sans-serif" font-size="11" font-weight="700" fill="#047857">+1, +2, ...</text>
  <text x="674" y="182" font-family="ui-monospace, monospace" font-size="10.5" font-weight="800" fill="#065f46">+2,147,483,647</text>
  <text x="674" y="196" font-family="system-ui, sans-serif" font-size="9.5" fill="#047857">(Int.MAX_VALUE)</text>
  <text x="495" y="122" text-anchor="end" font-family="system-ui, sans-serif" font-size="11" font-weight="700" fill="#b45309">... -2, -1</text>
  <text x="502" y="182" text-anchor="end" font-family="ui-monospace, monospace" font-size="10.5" font-weight="800" fill="#9f1239">-2,147,483,648</text>
  <text x="502" y="196" text-anchor="end" font-family="system-ui, sans-serif" font-size="9.5" fill="#be123c">(Int.MIN_VALUE)</text>
  <text x="586" y="124" text-anchor="middle" font-family="ui-monospace, monospace" font-size="11" font-weight="800" fill="#be123c">MAX + 1</text>
  <text x="586" y="140" text-anchor="middle" font-family="system-ui, sans-serif" font-size="10" font-weight="700" fill="#9f1239">wraps silently!</text>
</svg>
<div class="visual-caption">Figure 3.1 — Adding 1 to <code>Int.MAX_VALUE</code> crosses the bottom seam silently into <code>Int.MIN_VALUE</code> (no error thrown!). Use <code>Long</code> whenever totals can exceed ~2 billion.</div>
</div>

---

### Floating-Point (`Float` & `Double`) — Visually Seeing Why `0.1 + 0.2 != 0.3`!

In base-10, $\frac{1}{3} = 0.333333\dots$ repeats infinitely — you can't store it exactly in 6 decimal digits.
In **base-2 (binary)**, computers only sum powers of two ($\frac{1}{2}, \frac{1}{4}, \frac{1}{8}, \frac{1}{16}, \dots$). So **$\frac{1}{10} = 0.1$ repeats infinitely in binary** (`0.0001100110011...₂`)!

<div class="visual-box">
<svg viewBox="0 0 780 182" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="IEEE-754 64-bit Double memory layout and why 0.1 + 0.2 is not 0.3">
  <text x="390" y="22" text-anchor="middle" font-family="system-ui, sans-serif" font-size="13.5" font-weight="800" fill="#1e1b4b">Inside a 64-Bit Double (IEEE-754 Binary Scientific Notation)</text>
  <!-- 64-bit bar -->
  <rect x="26" y="38" width="46" height="44" rx="6" fill="#ffe4e6" stroke="#e11d48" stroke-width="2"/>
  <text x="49" y="58" text-anchor="middle" font-family="system-ui, sans-serif" font-size="11" font-weight="800" fill="#9f1239">Sign</text>
  <text x="49" y="73" text-anchor="middle" font-family="ui-monospace, monospace" font-size="10" fill="#be123c">1 bit</text>
  <rect x="78" y="38" width="168" height="44" rx="6" fill="#fef3c7" stroke="#d97706" stroke-width="2"/>
  <text x="162" y="58" text-anchor="middle" font-family="system-ui, sans-serif" font-size="11.5" font-weight="800" fill="#92400e">Exponent (2^e)</text>
  <text x="162" y="73" text-anchor="middle" font-family="ui-monospace, monospace" font-size="10.5" fill="#b45309">11 bits</text>
  <rect x="252" y="38" width="502" height="44" rx="6" fill="#ede9fe" stroke="#7F52FF" stroke-width="2"/>
  <text x="503" y="58" text-anchor="middle" font-family="system-ui, sans-serif" font-size="11.5" font-weight="800" fill="#4c1d95">Significand / Fraction — 52 Bits (≈ 15–17 decimal digits)</text>
  <text x="503" y="73" text-anchor="middle" font-family="ui-monospace, monospace" font-size="10.5" fill="#5b21b6">0.1 in binary = 0.000110011001100110011... (CUT OFF at bit 52!)</text>
  <!-- Resulting addition -->
  <rect x="52" y="102" width="676" height="66" rx="10" fill="#fff1f2" stroke="#fecdd3" stroke-width="1.8"/>
  <text x="390" y="126" text-anchor="middle" font-family="ui-monospace, monospace" font-size="12.5" font-weight="700" fill="#9f1239">0.1 (tiny round-up)  +  0.2 (tiny round-up)  =  0.30000000000000004</text>
  <text x="390" y="152" text-anchor="middle" font-family="system-ui, sans-serif" font-size="11.5" font-weight="700" fill="#065f46">Fix: Scientific math → abs(a - b) &lt; 1e-9   |   Money → Long paise OR BigDecimal("0.1")</text>
</svg>
</div>

<div class="callout callout-rule">
  <div class="callout-title">Two Iron Rules of Production Engineering</div>
  <ol style="margin:0.25rem 0 0 1.1rem;">
    <li><strong>Scientific / Engineering math:</strong> Never compare computed <code>Double</code>s with <code>==</code> — use tolerance <code>abs(a - b) &lt; 1e-9</code>.</li>
    <li><strong>Money / Billing:</strong> <strong>NEVER</strong> use <code>Double</code> or <code>Float</code>! Store exact integer paise (<code>Long</code>: <code>₹19.99 → 1999L</code>) or <code>BigDecimal("19.99")</code> (from a <code>String</code>, never <code>BigDecimal(0.1)</code>!).</li>
  </ol>
</div>

*(Special IEEE-754 values: `1.0 / 0.0 == Double.POSITIVE_INFINITY`, `0.0 / 0.0 == Double.NaN`, and `Double.NaN == Double.NaN` is **`false`** — always check `x.isNaN()`!)*

### Explicit Conversions (No Silent Widening!)
```kotlin
val count: Int = 10
val bigCount: Long = count            // ✗ COMPILE ERROR!
val bigCountOk: Long = count.toLong() // ✓ Explicit & honest!
```

<div class="callout callout-puzzle">
  <div class="callout-title">Put on Your Compiler Designer Hat — Puzzle #1</div>
  Every <code>Int</code> fits inside a <code>Long</code> with zero data loss! Why did Kotlin's designers forbid automatic <code>Int → Long</code> conversion and force you to type <code>.toLong()</code>? <em>(Hint: think about <code>==</code> and <code>Map</code>/<code>Set</code> keys!)</em>
</div>

<details>
<summary>Pause and reason it out — then click to reveal</summary>

1. **Equality & HashMap traps:** On the JVM, boxed `Integer(1).equals(Long(1))` is **`false`**! Allowing implicit widening in assignments while `mapOf(1L to "ok")[1]` quietly returns `null` causes maddening bugs.
2. **Overload surprises:** Calling `process(5)` when both `process(Long)` and `process(Double)` exist becomes subtle.

Requiring `.toLong()` guarantees **a type conversion NEVER happens behind your back!** *(Arithmetic like `1L + 3` still works smoothly via explicit overloads on `Long`.)*
</details>

---

## 2. Booleans & Short-Circuit Evaluation

`&&` (AND) and `||` (OR) evaluate **left-to-right and stop the moment the answer is already locked in**:

```mermaid
flowchart LR
    A["Evaluate Left:<br/>items.isNotEmpty()"] -->|"false! (STOP early)"| R1["Whole && is FALSE<br/>items[0] NEVER runs — Zero crash!"]
    A -->|"true (must check right)"| B["Evaluate Right:<br/>items[0].price > 100"] --> R2["Result of &&"]

    style A fill:#ede9fe,stroke:#7F52FF,color:#1e1b4b
    style R1 fill:#d1fae5,stroke:#059669,color:#065f46
    style B fill:#fef3c7,stroke:#d97706,color:#78350f
    style R2 fill:#e0f2fe,stroke:#0284c7,color:#0c4a6e
```

*(Bitwise operators in Kotlin use readable infix names instead of cryptic C symbols: `shl`, `shr`, `ushr`, `and`, `or`, `xor`, `inv()`.)*

---

## 3. Characters, Unicode (UTF-8 vs. UTF-16) & Immutable Strings

- `Char` (`'A'`, `'7'`, `'₹'`) is a true character, NOT a secret number (`'7'.digitToInt() == 7`, whereas `'7'.code == 55`!).
- **ASCII** covered only 128 English symbols. **Unicode** assigns a universal code point to every character on Earth (`'A'`, `'₹'`, `'అ'`, `'🚀'`).
- **UTF-8** (web/files/Linux) uses 1–4 variable bytes. **UTF-16** (JVM `String`/`Char` internal storage) uses 16-bit (`2-byte`) `Char` units — which means **emojis take TWO `Char`s (a surrogate pair)**!

<div class="visual-box">
<svg viewBox="0 0 780 188" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="UTF-8 vs JVM UTF-16 encoding for A, Rupee sign, and Rocket emoji">
  <text x="390" y="22" text-anchor="middle" font-family="system-ui, sans-serif" font-size="13.5" font-weight="800" fill="#1e1b4b">Why "🚀".length == 2 on the JVM: UTF-8 vs. UTF-16 Byte Layout</text>
  <!-- Column headers -->
  <text x="86" y="50" text-anchor="middle" font-family="system-ui, sans-serif" font-size="11.5" font-weight="800" fill="#475569">Symbol</text>
  <text x="275" y="50" text-anchor="middle" font-family="system-ui, sans-serif" font-size="11.5" font-weight="800" fill="#1d4ed8">UTF-8 (Web / Files / Python)</text>
  <text x="580" y="50" text-anchor="middle" font-family="system-ui, sans-serif" font-size="11.5" font-weight="800" fill="#5b21b6">UTF-16 (JVM / Kotlin String)</text>
  <!-- Row 1: 'A' -->
  <rect x="24" y="60" width="124" height="34" rx="6" fill="#f8fafc" stroke="#cbd5e1"/>
  <text x="86" y="82" text-anchor="middle" font-family="ui-monospace, monospace" font-size="13" font-weight="800" fill="#0f172a">'A' (U+0041)</text>
  <rect x="172" y="60" width="54" height="34" rx="6" fill="#dbeafe" stroke="#2563eb"/>
  <text x="199" y="81" text-anchor="middle" font-family="ui-monospace, monospace" font-size="11" font-weight="700" fill="#1e40af">0x41</text>
  <text x="240" y="82" font-family="system-ui, sans-serif" font-size="11" fill="#475569">1 byte</text>
  <rect x="442" y="60" width="94" height="34" rx="6" fill="#ede9fe" stroke="#7F52FF"/>
  <text x="489" y="81" text-anchor="middle" font-family="ui-monospace, monospace" font-size="11" font-weight="700" fill="#4c1d95">0x0041</text>
  <text x="550" y="82" font-family="system-ui, sans-serif" font-size="11" fill="#475569">1 Char → <tspan font-weight="800" fill="#065f46">.length = 1</tspan></text>
  <!-- Row 2: '₹' -->
  <rect x="24" y="102" width="124" height="34" rx="6" fill="#f8fafc" stroke="#cbd5e1"/>
  <text x="86" y="124" text-anchor="middle" font-family="ui-monospace, monospace" font-size="13" font-weight="800" fill="#0f172a">'₹' (U+20B9)</text>
  <g font-family="ui-monospace, monospace" font-size="11" font-weight="700" fill="#1e40af" text-anchor="middle">
    <rect x="172" y="102" width="48" height="34" rx="6" fill="#dbeafe" stroke="#2563eb"/><text x="196" y="123">0xE2</text>
    <rect x="224" y="102" width="48" height="34" rx="6" fill="#dbeafe" stroke="#2563eb"/><text x="248" y="123">0x82</text>
    <rect x="276" y="102" width="48" height="34" rx="6" fill="#dbeafe" stroke="#2563eb"/><text x="300" y="123">0xB9</text>
  </g>
  <text x="336" y="124" font-family="system-ui, sans-serif" font-size="11" fill="#475569">3 bytes</text>
  <rect x="442" y="102" width="94" height="34" rx="6" fill="#ede9fe" stroke="#7F52FF"/>
  <text x="489" y="123" text-anchor="middle" font-family="ui-monospace, monospace" font-size="11" font-weight="700" fill="#4c1d95">0x20B9</text>
  <text x="550" y="124" font-family="system-ui, sans-serif" font-size="11" fill="#475569">1 Char → <tspan font-weight="800" fill="#065f46">.length = 1</tspan></text>
  <!-- Row 3: '🚀' -->
  <rect x="24" y="144" width="124" height="34" rx="6" fill="#fff1f2" stroke="#e11d48"/>
  <text x="86" y="166" text-anchor="middle" font-family="ui-monospace, monospace" font-size="12.5" font-weight="800" fill="#9f1239">'🚀' (1F680)</text>
  <g font-family="ui-monospace, monospace" font-size="11" font-weight="700" fill="#1e40af" text-anchor="middle">
    <rect x="172" y="144" width="44" height="34" rx="6" fill="#dbeafe" stroke="#2563eb"/><text x="194" y="165">0xF0</text>
    <rect x="220" y="144" width="44" height="34" rx="6" fill="#dbeafe" stroke="#2563eb"/><text x="242" y="165">0x9F</text>
    <rect x="268" y="144" width="44" height="34" rx="6" fill="#dbeafe" stroke="#2563eb"/><text x="290" y="165">0x9A</text>
    <rect x="316" y="144" width="44" height="34" rx="6" fill="#dbeafe" stroke="#2563eb"/><text x="338" y="165">0x80</text>
  </g>
  <text x="370" y="166" font-family="system-ui, sans-serif" font-size="11" fill="#475569">4 B</text>
  <rect x="442" y="144" width="84" height="34" rx="6" fill="#ffe4e6" stroke="#e11d48" stroke-width="1.8"/>
  <text x="484" y="165" text-anchor="middle" font-family="ui-monospace, monospace" font-size="11" font-weight="800" fill="#9f1239">0xD83D</text>
  <rect x="530" y="144" width="84" height="34" rx="6" fill="#ffe4e6" stroke="#e11d48" stroke-width="1.8"/>
  <text x="572" y="165" text-anchor="middle" font-family="ui-monospace, monospace" font-size="11" font-weight="800" fill="#9f1239">0xDE80</text>
  <text x="624" y="166" font-family="system-ui, sans-serif" font-size="11" font-weight="800" fill="#be123c">2 Chars → .length = 2!</text>
</svg>
</div>

### Why Are `String`s Immutable?

<div class="callout callout-puzzle">
  <div class="callout-title">Put on Your Language Designer Hat — Puzzle #2</div>
  Why didn't Kotlin, Java, OR Python let you edit characters inside a <code>String</code> directly (<code>name[0] = 'B'</code>)? Think of <strong>3 things</strong> that would break if Strings were mutable!
</div>

<details>
<summary>Think first — then click to reveal</summary>

1. **String Pool sharing:** The JVM safely lets 10,000 variables point to one shared `"PENDING"` in memory. Mutable strings would corrupt 9,999 variables at once!
2. **Safe `HashMap` keys:** Mutating a key string would change its `hashCode()`, making the key vanish inside the map!
3. **Security & thread safety:** Validating `"/safe/report.txt"` before opening it means nothing if another thread mutates it to `"/etc/passwd"` a microsecond later!

**Performance Trap:** Because Strings are immutable, doing `result += "$i,"` inside a 100,000-iteration loop allocates and copies a brand-new giant String every iteration ($O(n^2)$)! Always use **`buildString { append(...) }`** inside loops ($O(n)$)!
</details>

---

## 4. Arrays vs. Lists: Seeing Contiguous Memory vs. Boxing!

An **Array** allocates **one unbroken strip of RAM** of fixed size so finding index `i` is a single $O(1)$ math step:
$$\text{address}(i) = \text{startAddress} + i \times \text{elementSize}$$

Look at the dramatic RAM difference between **`IntArray`** (raw unboxed numbers) and **`Array<Int>` / `List<Int>`** (boxed Heap references!):

<div class="visual-box">
<svg viewBox="0 0 780 218" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Memory layout comparing contiguous IntArray vs boxed Array of Int">
  <defs>
    <marker id="arr-box" viewBox="0 0 10 10" refX="8" refY="5" markerWidth="6" markerHeight="6" orient="auto">
      <path d="M 0 1 L 10 5 L 0 9 z" fill="#7F52FF"/>
    </marker>
  </defs>
  <!-- TOP: IntArray (Contiguous raw 4-byte ints) -->
  <text x="26" y="24" font-family="system-ui, sans-serif" font-size="13" font-weight="800" fill="#065f46">IntArray(4) — Contiguous Raw 32-bit Ints (Blazing CPU Cache Speed!)</text>
  <g font-family="ui-monospace, monospace" text-anchor="middle">
    <rect x="26" y="34" width="110" height="44" rx="4" fill="#d1fae5" stroke="#059669" stroke-width="2"/>
    <text x="81" y="54" font-size="13" font-weight="800" fill="#064e3b">10</text>
    <text x="81" y="70" font-size="9.5" fill="#047857">[0] #1000</text>
    <rect x="136" y="34" width="110" height="44" rx="4" fill="#d1fae5" stroke="#059669" stroke-width="2"/>
    <text x="191" y="54" font-size="13" font-weight="800" fill="#064e3b">20</text>
    <text x="191" y="70" font-size="9.5" fill="#047857">[1] #1004</text>
    <rect x="246" y="34" width="110" height="44" rx="4" fill="#d1fae5" stroke="#059669" stroke-width="2"/>
    <text x="301" y="54" font-size="13" font-weight="800" fill="#064e3b">30</text>
    <text x="301" y="70" font-size="9.5" fill="#047857">[2] #1008</text>
    <rect x="356" y="34" width="110" height="44" rx="4" fill="#d1fae5" stroke="#059669" stroke-width="2"/>
    <text x="411" y="54" font-size="13" font-weight="800" fill="#064e3b">40</text>
    <text x="411" y="70" font-size="9.5" fill="#047857">[3] #1012</text>
  </g>
  <text x="486" y="60" font-family="system-ui, sans-serif" font-size="11.5" font-weight="700" fill="#047857">Zero pointers · 16 bytes total!</text>
  <!-- BOTTOM: Array<Int> (References -> Boxed Heap Integer objects) -->
  <text x="26" y="112" font-family="system-ui, sans-serif" font-size="13" font-weight="800" fill="#4c1d95">Array&lt;Int&gt; / List&lt;Int&gt; — Array of References Pointing to Boxed Heap Objects</text>
  <g font-family="ui-monospace, monospace" text-anchor="middle">
    <rect x="26" y="122" width="110" height="34" rx="4" fill="#ede9fe" stroke="#7F52FF" stroke-width="1.8"/>
    <text x="81" y="143" font-size="11" font-weight="700" fill="#4c1d95">ref 0x4A10</text>
    <rect x="136" y="122" width="110" height="34" rx="4" fill="#ede9fe" stroke="#7F52FF" stroke-width="1.8"/>
    <text x="191" y="143" font-size="11" font-weight="700" fill="#4c1d95">ref 0x9C20</text>
    <rect x="246" y="122" width="110" height="34" rx="4" fill="#ede9fe" stroke="#7F52FF" stroke-width="1.8"/>
    <text x="301" y="143" font-size="11" font-weight="700" fill="#4c1d95">ref 0x2F08</text>
  </g>
  <!-- Arrows to scattered Heap boxes -->
  <line x1="81" y1="158" x2="100" y2="178" stroke="#7F52FF" stroke-width="1.8" marker-end="url(#arr-box)"/>
  <line x1="191" y1="158" x2="290" y2="178" stroke="#7F52FF" stroke-width="1.8" marker-end="url(#arr-box)"/>
  <line x1="301" y1="158" x2="480" y2="178" stroke="#7F52FF" stroke-width="1.8" marker-end="url(#arr-box)"/>
  <rect x="46" y="182" width="142" height="28" rx="6" fill="#fef3c7" stroke="#d97706"/>
  <text x="117" y="200" text-anchor="middle" font-family="ui-monospace, monospace" font-size="10.5" font-weight="700" fill="#92400e">Integer(10) [16B]</text>
  <rect x="226" y="182" width="142" height="28" rx="6" fill="#fef3c7" stroke="#d97706"/>
  <text x="297" y="200" text-anchor="middle" font-family="ui-monospace, monospace" font-size="10.5" font-weight="700" fill="#92400e">Integer(20) [16B]</text>
  <rect x="416" y="182" width="142" height="28" rx="6" fill="#fef3c7" stroke="#d97706"/>
  <text x="487" y="200" text-anchor="middle" font-family="ui-monospace, monospace" font-size="10.5" font-weight="700" fill="#92400e">Integer(30) [16B]</text>
  <text x="576" y="198" font-family="system-ui, sans-serif" font-size="11" fill="#64748b">Scattered on Heap!</text>
</svg>
<div class="visual-caption">Figure 3.2 — In everyday Kotlin, prefer <code>List</code> / <code>MutableList</code> (resizes cleanly + content <code>==</code>). Reach for <code>IntArray</code>/<code>DoubleArray</code> only for heavy numerical loops!</div>
</div>

<div class="callout callout-trap">
  <div class="callout-title">Classic JVM Array Equality Trap</div>
  <code>arrayOf(1, 2) == arrayOf(1, 2)</code> returns <strong><code>false</code></strong> (compares RAM addresses — use <code>.contentEquals()</code>!). Meanwhile <code>listOf(1, 2) == listOf(1, 2)</code> returns <strong><code>true</code></strong>!
</div>

---

## 5. Control Flow, Ranges & Labeled Jumps

Kotlin makes branching clean and expressive (see [Control flow](https://kotlinlang.org/docs/control-flow.html) & [Ranges](https://kotlinlang.org/docs/ranges.html)):

```kotlin
// 1. `when` with ranges, commas, and fallback
val label = when (code) {
    in 200..299 -> "Success"
    401, 403 -> "Auth Error"
    404 -> "Not Found"
    in 500..599 -> "Server Error"
    else -> "Other ($code)"
}

// 2. Argument-less `when` — cleanest replacement for ugly if / else-if ladders!
val reactorState = when {
    tempK > 450.0 -> "CRITICAL"
    pressureBar > 12.0 -> "HIGH_PRESSURE"
    else -> "SAFE"
}
```

| Range Expression | Elements Generated | Common Use |
| :--- | :--- | :--- |
| `1..5` | `1, 2, 3, 4, 5` | Inclusive bounds |
| `0..<5` *(or `0 until 5`)* | `0, 1, 2, 3, 4` | **0-based indexing (`0..<list.size`)** |
| `5 downTo 1` | `5, 4, 3, 2, 1` | Counting backwards *(Note: `5..1` is EMPTY!)* |
| `1..10 step 2` | `1, 3, 5, 7, 9` | Custom increment |

*(Labeled jumps: use `outer@ for (...) { for (...) { if (found) break@outer } }` to exit nested loops unambiguously.)*

---

## 6. Null Safety: Abolishing the Billion-Dollar Mistake at Compile Time

In Java or Python, `String` secretly means *"a `String` OR `null` — good luck!"* → crashes at 2 AM in production!

<div class="callout callout-puzzle">
  <div class="callout-title">Put on Your Compiler Designer Hat — Puzzle #3</div>
  You still need to represent "absent values" (like an optional middle name or coupon code). How can you allow absence <strong>while proving at compile time</strong> that nobody can ever call <code>.length</code> on a <code>null</code>?
</div>

<details>
<summary>Design the type rule yourself — then click to reveal</summary>

**Split every type into TWO distinct types!**
- `String` = **guaranteed non-null** (cannot ever hold `null` → calling `.length` is ALWAYS 100% safe!).
- `String?` = **nullable** (`String ∪ {null}` → compiler *forbids* calling `.length` until you prove it isn't null!).
</details>

<div class="visual-box">
<svg viewBox="0 0 760 190" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="Venn diagram of String nested inside String?">
  <!-- Outer set: String? -->
  <ellipse cx="380" cy="96" rx="310" ry="80" fill="#fef3c7" stroke="#d97706" stroke-width="2.5" stroke-dasharray="7,4"/>
  <text x="580" y="54" text-anchor="middle" font-family="ui-monospace, monospace" font-size="15" font-weight="800" fill="#92400e">String?</text>
  <text x="580" y="74" text-anchor="middle" font-family="system-ui, sans-serif" font-size="11" fill="#b45309">(Nullable — must guard!)</text>
  <!-- null element -->
  <circle cx="585" cy="122" r="24" fill="#ffe4e6" stroke="#e11d48" stroke-width="2"/>
  <text x="585" y="127" text-anchor="middle" font-family="ui-monospace, monospace" font-size="12" font-weight="800" fill="#9f1239">null</text>
  <!-- Inner set: String -->
  <ellipse cx="275" cy="98" rx="185" ry="58" fill="#d1fae5" stroke="#059669" stroke-width="2.5"/>
  <text x="275" y="76" text-anchor="middle" font-family="ui-monospace, monospace" font-size="16" font-weight="800" fill="#065f46">String</text>
  <text x="275" y="98" text-anchor="middle" font-family="ui-monospace, monospace" font-size="11.5" fill="#047857">"Ananya" · "" · "Kotlin" · ...</text>
  <text x="275" y="122" text-anchor="middle" font-family="system-ui, sans-serif" font-size="11" font-weight="700" fill="#065f46">✓ Guaranteed NON-NULL · .length always safe!</text>
</svg>
<div class="visual-caption">Figure 3.3 — Set-theoretically, <code>String</code> is a strict subset (subtype) of <code>String?</code>. Every <code>String</code> is a valid <code>String?</code>, never the reverse without checking!</div>
</div>

### Which Null-Safety Tool Should I Reach For? (Decision Flowchart)

```mermaid
flowchart TD
    Q0["You have a nullable value: x: String?"] --> Q1{"Need a fallback value<br/>or early return/throw?"}
    Q1 -->|"Yes!"| A1["Elvis Operator (?:)<br/>val city = user?.city ?: &quot;Unknown&quot;<br/>val city = user?.city ?: return"]
    Q1 -->|"No"| Q2{"Just calling a property/method<br/>and okay with null result?"}
    Q2 -->|"Yes!"| A2["Safe Call (?.)<br/>val len: Int? = x?.length"]
    Q2 -->|"No"| Q3{"Need multiple lines of logic<br/>when non-null?"}
    Q3 -->|"Yes!"| A3["if (x != null) Smart Cast<br/>or x?.let { ... }"]
    Q3 -->|"No — I want to crash if null!"| A4["Not-Null Assertion (!!)<br/>CODE SMELL — avoid in production!"]

    style Q0 fill:#ede9fe,stroke:#7F52FF,stroke-width:2px,color:#1e1b4b
    style A1 fill:#d1fae5,stroke:#059669,stroke-width:2px,color:#064e3b
    style A2 fill:#e0f2fe,stroke:#0284c7,stroke-width:2px,color:#0c4a6e
    style A3 fill:#d1fae5,stroke:#059669,stroke-width:2px,color:#064e3b
    style A4 fill:#ffe4e6,stroke:#e11d48,stroke-width:2px,color:#9f1239
```

<div class="callout callout-puzzle">
  <div class="callout-title">Put on Your Compiler Designer Hat — Puzzle #4 (Smart Cast Nuance!)</div>
  Look at <code>class Box { var label: String? = "Fragile" }</code>. Inside a method, you write:
  <code>if (label != null) { println(label.length) }</code> — and Kotlin <strong>REFUSES to compile</strong> (<em>"Smart cast to 'String' is impossible"</em>)! Why did it smart-cast a local <code>val</code> happily, yet refuse a mutable <code>var</code> property?
</div>

<details>
<summary>Think like a paranoid compiler — then click to reveal</summary>

Because `label` is a **mutable `var` property on an object**! Between `if (label != null)` and `label.length`, **another thread** (or a custom getter) could overwrite `box.label = null`!
**Clean Idiomatic Fix:** Snapshot into an immutable local `val` (`val current = label; if (current != null) println(current.length)`) or use `label?.let { println(it.length) }`!
</details>

---

## 7. Cross-Language Rosetta Stone: The Language Lens

| Concept | <span class="badge badge-kt">Kotlin</span> | <span class="badge badge-py">Python</span> | <span class="badge badge-java">Java</span> |
| :--- | :--- | :--- | :--- |
| **Integer overflow** | Silent 32/64-bit wrap (`Int`, `Long`) | Never overflows (arbitrary-size `int`) | Silent 32/64-bit wrap (`int`, `long`) |
| **`0.1 + 0.2 == 0.3`** | `false` (use `Long` paise / `BigDecimal("0.1")`) | `false` (use `Decimal("0.1")`) | `false` (use `BigDecimal("0.1")`) |
| **Implicit `Int → Long`** | <span class="badge badge-err">Forbidden</span> (explicit `.toLong()`) | N/A (unified `int`) | <span class="badge badge-ok">Allowed</span> |
| **Strings** | Immutable (UTF-16 internally) | Immutable (flexible Unicode) | Immutable (Latin-1 / UTF-16) |
| **Null safety** | <span class="badge badge-ok">Compile-time (`T` vs `T?`)</span> | Runtime (`None`; optional `mypy`) | Runtime (`null`; `Optional<T>`) |
| **Ranges** | `1..5`, `0..<5`, `5 downTo 1 step 2` | `range(1, 6)`, `range(0, 5)` | `for (int i = 0; i < 5; i++)` |

---

<div class="callout callout-tutor">
  <div class="callout-title">Ask Your AI Tutor (Dig Deeper!)</div>
  <ul>
    <li><em>"Walk me through 4-bit Two's Complement integers (-8 to +7) and show me why <code>7 + 1</code> wraps around to <code>-8</code> with zero extra hardware!"</em></li>
    <li><em>"Why does <code>Double.NaN == Double.NaN</code> return <code>false</code>, yet <code>listOf(Double.NaN) == listOf(Double.NaN)</code> returns <code>true</code> in Kotlin?"</em></li>
    <li><em>"Give me 5 sneaky null-safety &amp; smart-cast puzzles and let me predict which compile."</em></li>
  </ul>
</div>

---

## Next Steps
1. Run [`examples/DataAndNullSafety.kt`](examples/DataAndNullSafety.kt) in Kotlin Playground!
2. Challenge yourself with **[Module 03 Quiz](quiz.md)**.
3. Complete **[Module 03 Assignment](assignment.md)** — including reviewing an AI's buggy Billing PR!
