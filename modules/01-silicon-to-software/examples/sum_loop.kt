/**
 * Module 01 Example: Seeing What the Kotlin Compiler Produces.
 *
 * Run this in https://play.kotlinlang.org/ or in IntelliJ IDEA.
 * In IntelliJ IDEA, try: Tools -> Kotlin -> Show Kotlin Bytecode -> Decompile
 */

fun sumSquares(n: Int): Long {
    var total = 0L
    for (i in 1..n) {
        total += i.toLong() * i.toLong()
    }
    return total
}

fun secondsPerDay(): Int {
    // Compiler optimization (Constant Folding):
    // The Kotlin compiler computes 24 * 60 * 60 = 86400 at compile time!
    // In the compiled bytecode, 24 and 60 don't even exist — only 86400.
    return 24 * 60 * 60
}

fun main() {
    println("sumSquares(10) = ${sumSquares(10)}")
    println("secondsPerDay() = ${secondsPerDay()}")

    // Warm-up + timing demo (JVM JIT compiler kicks in when a loop runs hot!)
    val iterations = 2_000_000
    for (run in 1..5) {
        val startNs = System.nanoTime()
        val result = sumSquares(iterations)
        val elapsedMs = (System.nanoTime() - startNs) / 1_000_000.0
        println("Run $run: result=$result in ${"%.2f".format(elapsedMs)} ms")
    }
}
