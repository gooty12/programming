/**
 * Module 04 Examples: Stack vs. Heap, Pass-by-Value of References,
 * Equality (== vs ===), JVM Boxing Cache, Shallow vs. Deep Copy,
 * equals/hashCode Contract, and Special Types (Any, Unit, Nothing).
 *
 * Run at https://play.kotlinlang.org/ or in IntelliJ IDEA.
 */

// 1. Pass-by-value of references demo
fun tryToMutate(list: MutableList<String>, number: Int) {
    // Mutating the Heap object that `list` points to IS visible to the caller!
    list.add("Added inside function")

    // Note: In Kotlin, parameters are implicitly `val` (cannot reassign `list = ...` or `number = ...`),
    // which already prevents one whole category of confusion compared to Java/Python!
    val localCopy = number + 100
    println("  Inside tryToMutate: localCopy=$localCopy, list=$list")
}

// 2. JVM Boxed Integer Cache Puzzle (-128..127)
fun demoEqualityAndBoxing() {
    println("=== 1. Structural (==) vs. Referential (===) & JVM Boxing ===")
    val a: Int = 100
    val boxedA1: Int? = a
    val boxedA2: Int? = a
    println("For 100   -> == : ${boxedA1 == boxedA2}, === : ${boxedA1 === boxedA2}  (Cached!)")

    val b: Int = 10_000
    val boxedB1: Int? = b
    val boxedB2: Int? = b
    println("For 10000 -> == : ${boxedB1 == boxedB2}, === : ${boxedB1 === boxedB2}  (Two heap objects!)")
}

// 3. Shallow Copy vs. Deep Copy trap!
data class ShoppingCart(val owner: String, val items: MutableList<String>) {
    // A proper deep copy duplicates the nested mutable list too!
    fun deepCopy(owner: String = this.owner): ShoppingCart =
        ShoppingCart(owner = owner, items = items.toMutableList())
}

fun demoShallowVsDeepCopy() {
    println("\n=== 2. Shallow Copy vs. Deep Copy ===")
    val original = ShoppingCart("Ananya", mutableListOf("Coffee", "Sugar"))

    // Kotlin's auto-generated `.copy()` is a SHALLOW copy!
    val shallowClone = original.copy(owner = "Vikram")
    shallowClone.items.add("Chocolates") // Mutates the SHARED MutableList on the Heap!

    println("After mutating shallowClone:")
    println("  original.items     = ${original.items}  <-- CORRUPTED!")
    println("  shallowClone.items = ${shallowClone.items}")
    println("  Same list object?  = ${original.items === shallowClone.items}")

    // Now compare with deepCopy():
    val safeOriginal = ShoppingCart("Ananya", mutableListOf("Coffee", "Sugar"))
    val deepClone = safeOriginal.deepCopy(owner = "Vikram")
    deepClone.items.add("Chocolates")

    println("After mutating deepClone:")
    println("  safeOriginal.items = ${safeOriginal.items}  <-- UNTOUCHED!")
    println("  deepClone.items    = ${deepClone.items}")
}

// 4. Breaking vs. Respecting the equals() / hashCode() Contract
class BrokenBatchId(val code: String) {
    // Overrides equals() WITHOUT overriding hashCode() — HUGE BUG!
    override fun equals(other: Any?): Boolean =
        other is BrokenBatchId && other.code == this.code
}

data class ProperBatchId(val code: String) // Generates matching equals() AND hashCode()!

fun demoEqualsAndHashCode() {
    println("\n=== 3. The equals() / hashCode() Contract ===")
    val brokenSet = hashSetOf(BrokenBatchId("B-101"))
    val lookupBroken = BrokenBatchId("B-101")
    println("BrokenBatchId equals?       : ${BrokenBatchId("B-101") == lookupBroken}")
    println("Found in HashSet?           : ${lookupBroken in brokenSet}  <-- LOST IN HASHSET!")

    val properSet = hashSetOf(ProperBatchId("B-101"))
    val lookupProper = ProperBatchId("B-101")
    println("ProperBatchId equals?       : ${ProperBatchId("B-101") == lookupProper}")
    println("Found in HashSet?           : ${lookupProper in properSet}  <-- FOUND!")
}

// 5. Special Types: Any, Unit, Nothing
fun failWithError(message: String): Nothing {
    throw IllegalArgumentException(message)
}

fun requirePositivePort(rawPort: String?): Int {
    // Notice how `failWithError(...)` returns `Nothing`, which is a subtype of `Int`!
    // That is why the compiler allows `Int` on the left and `Nothing` on the right of `?:`!
    val port: Int = rawPort?.toIntOrNull() ?: failWithError("Invalid port: $rawPort")
    if (port <= 0) failWithError("Port must be positive")
    return port
}

fun demoSpecialTypes() {
    println("\n=== 4. Special Types: Any, Unit, Nothing ===")
    val unitValue: Unit = println("println() literally returns the singleton object: Unit")
    println("Value of Unit: $unitValue (same object? ${unitValue === Unit})")

    val anything: Any = "Can hold any non-null value"
    val anythingOrNull: Any? = null
    println("Any=$anything, Any?=$anythingOrNull")

    println("Valid port parsed: ${requirePositivePort("8080")}")
}

fun main() {
    println("=== 0. References & Function Calls ===")
    val groceries = mutableListOf("Milk")
    val count = 10
    tryToMutate(groceries, count)
    println("  Back in main: count=$count, groceries=$groceries\n")

    demoEqualityAndBoxing()
    demoShallowVsDeepCopy()
    demoEqualsAndHashCode()
    demoSpecialTypes()
}
