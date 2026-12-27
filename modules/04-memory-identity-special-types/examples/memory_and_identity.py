"""Module 04 Comparison: Memory, Identity (`is` vs `==`), References, and Copy in Python.

Run from repository root:
    python3 modules/04-memory-identity-special-types/examples/memory_and_identity.py
"""

import copy
import sys


def mutate_vs_rebind(items: list[str], number: int) -> None:
    # 1. Mutating the Heap list object IS visible to caller:
    items.append("Added inside function")
    # 2. Rebinding the local parameter name ONLY changes the local arrow!
    items = ["Completely new list"]
    number = 999
    print(f"  Inside function: items={items}, number={number}")


def main() -> None:
    print("=== 1. Pass-by-Object-Reference in Python ===")
    my_list = ["Milk"]
    my_num = 10
    mutate_vs_rebind(my_list, my_num)
    print(f"  Back in main   : my_list={my_list}, my_num={my_num}")

    print("\n=== 2. Python Identity (`is`) vs. Structural Equality (`==`) ===")
    a = [1, 2, 3]
    b = [1, 2, 3]
    print(f"a == b (same content?) : {a == b}")
    print(f"a is b (same address?) : {a is b}  (id(a)={id(a)}, id(b)={id(b)})")

    # Python ALSO caches small integers (-5 to 256)!
    small_1 = 100
    small_2 = int("100")
    big_1 = 10_000
    big_2 = int("10000")
    print(f"100 is int('100')      : {small_1 is small_2}  (CPython caches -5..256!)")
    print(f"10000 is int('10000')  : {big_1 is big_2}  (Separate Heap objects!)")

    print("\n=== 3. Shallow Copy vs. Deep Copy ===")
    cart = {"owner": "Ananya", "items": ["Coffee", "Sugar"]}
    shallow = copy.copy(cart)
    shallow["items"].append("Chocolates")
    print(f"After shallow copy mutation -> original cart: {cart}")

    cart2 = {"owner": "Ananya", "items": ["Coffee", "Sugar"]}
    deep = copy.deepcopy(cart2)
    deep["items"].append("Chocolates")
    print(f"After deep copy mutation    -> original cart: {cart2}")

    print("\n=== 4. CPython Reference Counting Peek ===")
    obj = ["hello"]
    print(f"Refcount of obj (1 var + 1 arg to getrefcount): {sys.getrefcount(obj)}")
    alias = obj
    print(f"After `alias = obj`                           : {sys.getrefcount(obj)}")
    del alias
    print(f"After `del alias`                             : {sys.getrefcount(obj)}")


if __name__ == "__main__":
    main()
