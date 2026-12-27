"""Module 01 Example: Inspecting Python Bytecode with the `dis` module.

Run this file from the repository root:
    python3 modules/01-silicon-to-software/examples/sum_loop.py

Watch how a 4-line Python function turns into tiny step-by-step instructions
for Python's virtual machine (CPython).
"""

import dis
import time


def sum_squares(n: int) -> int:
    """Return 1^2 + 2^2 + ... + n^2."""
    total = 0
    for i in range(1, n + 1):
        total += i * i
    return total


def demo_constant_folding() -> int:
    """Notice how Python's compiler pre-computes 24 * 60 * 60 = 86400 at compile time!"""
    seconds_per_day = 24 * 60 * 60
    return seconds_per_day


if __name__ == "__main__":
    print("=== 1. Running sum_squares(10) ===")
    print("Result:", sum_squares(10))

    print("\n=== 2. Python Bytecode for sum_squares ===")
    print("Notice how every single operation goes through dynamic Python VM opcodes:")
    dis.dis(sum_squares)

    print("\n=== 3. Compiler Optimization: Constant Folding ===")
    print("Look closely at the bytecode below — can you find 24 or 60 anywhere?")
    dis.dis(demo_constant_folding)

    print("\n=== 4. Quick Timing Experiment (n = 2_000_000) ===")
    start = time.perf_counter()
    ans = sum_squares(2_000_000)
    elapsed_ms = (time.perf_counter() - start) * 1000
    print(f"sum_squares(2_000_000) = {ans} in {elapsed_ms:.1f} ms")
