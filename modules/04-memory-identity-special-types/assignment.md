# Module 04 Assignment: Memory Detective, Deep Copies & Contract Audits

> **Goal:** Make Stack/Heap arrows second nature, build a rock-solid deep-copy & immutable design, test the `equals`/`hashCode` contract live, and review a sneaky AI-generated PR.

---

## Task 1: Run & Compare Kotlin + Python Memory Labs

1. Run [`examples/MemoryAndIdentity.kt`](examples/MemoryAndIdentity.kt) in [Kotlin Playground](https://play.kotlinlang.org/).
2. Run [`examples/memory_and_identity.py`](examples/memory_and_identity.py) locally:
   ```bash
   python3 modules/04-memory-identity-special-types/examples/memory_and_identity.py
   ```
3. **Experiment:** In `MemoryAndIdentity.kt`, change `100` to `127`, then `128`, then `-128`, then `-129` and verify the exact boundary of the JVM boxed `Integer` cache!
4. **Short Answer:** In `memory_and_identity.py`, notice `sys.getrefcount(obj)` prints **`2`** right after `obj = ["hello"]` (even though only 1 variable `obj` exists!). Why is it `2` instead of `1`? *(Hint: Passing `obj` as an argument into `getrefcount(...)` temporarily creates a second reference inside `getrefcount`'s stack frame!)*

---

## Task 2: The "Disappearing Map Key" Experiment

Write a small Kotlin program demonstrating **both** ways an object can "vanish" from a `HashSet` / `HashMap`:
1. **Case A (Missing `hashCode`):** Create a regular class `SensorKey(val plantId: String, val sensorNo: Int)` that overrides `equals` properly, forgets `hashCode`, inserts an instance into a `HashMap<SensorKey, Double>`, and fails to retrieve it with an equal `SensorKey`.
2. **Case B (Mutated Key):** Create a `data class MutableTag(var name: String)`. Insert `val tag = MutableTag("REACTOR-A")` into a `HashSet`. Now execute `tag.name = "REACTOR-B"`.
   - Print `tag in set`!
   - Print `MutableTag("REACTOR-A") in set`!
   - Print `MutableTag("REACTOR-B") in set`!
   - Print `set.size` and `set.toList()`!
   - **Explain in 3 sentences** (using the Library Shelf mental model!) why `set` STILL contains 1 element yet `in set` returns **`false`** for ALL THREE checks!!

---

## Task 3: Redesign for Immutability vs. Deep Copy

Consider a recipe/formulation object for a chemical batch:
```kotlin
data class ChemicalComponent(val name: String, var grams: Double)
data class Formulation(val batchName: String, val components: MutableList<ChemicalComponent>)
```
1. **First**, demonstrate in `main()` how modifying a `.copy()` of `Formulation` corrupts the original in **two distinct levels**:
   - Level 1: Adding a new component to the copied list corrupts the original list.
   - Level 2: Even if you copied the list (`components.toMutableList()`), changing `copy.components[0].grams = 999.0` STILL corrupts the original `ChemicalComponent`! *(Draw the 3-level Heap diagram to see why!)*
2. **Second**, write a true **`deepCopy()`** function for `Formulation` that copies *both* the list AND every `ChemicalComponent` inside it — and prove in `main()` that the original is untouched.
3. **Third (Engineering Taste!):** Now redesign `ChemicalComponent` and `Formulation` to be **completely immutable** (`val` + read-only `List<ChemicalComponent>`), and write a helper function `withUpdatedGrams(componentName: String, newGrams: Double): Formulation` that returns a safely updated copy without mutating anything! Compare how much simpler & safer the immutable design is.

---

## Task 4: Review the AI's PR (Agentic-Era Challenge)

An AI agent generated this **User Session & Caching Utility** in Kotlin. It compiles cleanly and passes a trivial happy-path smoke test — **yet it hides 6 nasty memory, equality, and type-design bugs!**

```kotlin
// AI-Generated Pull Request — Put on your Staff Engineer hat!
class SessionKey(var userId: String, val deviceId: String) {
    override fun equals(other: Any?): Boolean {
        if (other !is SessionKey) return false
        return this.userId == other.userId && this.deviceId == other.deviceId
    }
}

data class UserPreferences(val theme: String, val pinnedTabs: MutableList<String>)

object SessionStore {
    private val cache = mutableMapOf<SessionKey, UserPreferences>()
    private val auditHistory = mutableListOf<String>() // Never cleared!

    fun saveSession(key: SessionKey, prefs: UserPreferences) {
        // Make a "safe backup copy" before storing
        val backup = prefs.copy()
        cache[key] = backup
        auditHistory.add("Saved session for ${key.userId} at ${System.currentTimeMillis()}")
    }

    fun isSameCachedId(a: Int?, b: Int?): Boolean {
        return a === b
    }

    fun getThemeOrFail(key: SessionKey): String {
        val prefs = cache[key]
        if (prefs == null) {
            throw IllegalStateException("No session found")
        } else {
            return prefs.theme
        }
    }
}
```

**Your Code Review Task:**
1. Identify **all 6 bugs / design flaws** (look carefully at `SessionKey`, `backup = prefs.copy()`, `auditHistory`, `a === b`, and `getThemeOrFail` — plus how `Nothing` + `?:` simplifies `getThemeOrFail` to a single clean line!).
2. For each issue, explain **the exact runtime failure** that would occur in production after 10,000 real users use this code.
3. Provide a clean, production-grade Kotlin rewrite!

---

## Check Your Work with Your AI Tutor
Ask Antigravity:
> *"Review my answers to Module 04 Assignment Tasks 2, 3, and 4. Quiz me on whether I truly understood the 2-level shallow copy trap in Task 3 and all 6 issues in Task 4's PR review!"*
