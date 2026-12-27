"""Module 02 Whirlwind Tour: The exact same program in Python.

Run from repository root:
    python3 modules/02-learning-a-language/examples/order_summary.py

Compare line-by-line with OrderSummary.kt and OrderSummary.java!
"""

from dataclasses import dataclass
from typing import Optional


@dataclass(frozen=True)
class OrderItem:
    name: str
    unit_price_rupees: int
    quantity: int
    category: str


def discount_rate_for(coupon_code: Optional[str] = None) -> float:
    code = coupon_code.upper() if coupon_code is not None else None
    match code:
        case "WELCOME10":
            return 0.10
        case "FESTIVE20":
            return 0.20
        case _:
            return 0.0


def calculate_subtotal(items: list[OrderItem]) -> int:
    subtotal = 0
    for item in items:
        subtotal += item.unit_price_rupees * item.quantity
    return subtotal


def format_receipt(
    customer_name: str,
    items: list[OrderItem],
    coupon_code: Optional[str] = None,
) -> str:
    subtotal = calculate_subtotal(items)
    rate = discount_rate_for(coupon_code)
    discount = int(subtotal * rate)
    after_discount = subtotal - discount
    shipping = 0 if after_discount >= 500 else 49
    grand_total = after_discount + shipping

    return (
        f"=== Receipt for {customer_name} ===\n"
        f"Items count : {len(items)}\n"
        f"Subtotal    : Rs.{subtotal}\n"
        f"Discount    : -Rs.{discount} ({int(rate * 100)}%)\n"
        f"Shipping    : Rs.{shipping}\n"
        f"---------------------------------\n"
        f"Grand Total : Rs.{grand_total}"
    )


if __name__ == "__main__":
    cart = [
        OrderItem(name="Filter Coffee Powder", unit_price_rupees=240, quantity=2, category="Grocery"),
        OrderItem(name="Ceramic Mug", unit_price_rupees=180, quantity=1, category="Home"),
    ]

    print(format_receipt(customer_name="Ananya", items=cart, coupon_code="welcome10"))
    print()
    print(format_receipt(customer_name="Ananya", items=cart))
