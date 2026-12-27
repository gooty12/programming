import java.util.List;

/**
 * Module 02 Whirlwind Tour: The exact same program in modern Java (Java 17+).
 * Compare how Java expresses the exact same concepts as OrderSummary.kt!
 */
public class OrderSummary {

    // Java 16+ `record` is Java's closest counterpart to Kotlin's `data class`
    record OrderItem(String name, int unitPriceRupees, int quantity, String category) {}

    static double discountRateFor(String couponCode) {
        if (couponCode == null) {
            return 0.0;
        }
        return switch (couponCode.toUpperCase()) {
            case "WELCOME10" -> 0.10;
            case "FESTIVE20" -> 0.20;
            default -> 0.0;
        };
    }

    static int calculateSubtotal(List<OrderItem> items) {
        int subtotal = 0;
        for (OrderItem item : items) {
            subtotal += item.unitPriceRupees() * item.quantity();
        }
        return subtotal;
    }

    // Java has NO default parameters — so you must write an overload!
    static String formatReceipt(String customerName, List<OrderItem> items) {
        return formatReceipt(customerName, items, null);
    }

    static String formatReceipt(String customerName, List<OrderItem> items, String couponCode) {
        int subtotal = calculateSubtotal(items);
        double rate = discountRateFor(couponCode);
        int discount = (int) (subtotal * rate);
        int afterDiscount = subtotal - discount;
        int shipping = (afterDiscount >= 500) ? 0 : 49;
        int grandTotal = afterDiscount + shipping;

        return """
            === Receipt for %s ===
            Items count : %d
            Subtotal    : Rs.%d
            Discount    : -Rs.%d (%d%%)
            Shipping    : Rs.%d
            ---------------------------------
            Grand Total : Rs.%d""".formatted(
                customerName, items.size(), subtotal, discount, (int) (rate * 100), shipping, grandTotal
            );
    }

    public static void main(String[] args) {
        List<OrderItem> cart = List.of(
            new OrderItem("Filter Coffee Powder", 240, 2, "Grocery"),
            new OrderItem("Ceramic Mug", 180, 1, "Home")
        );

        System.out.println(formatReceipt("Ananya", cart, "welcome10"));
        System.out.println();
        System.out.println(formatReceipt("Ananya", cart));
    }
}
