/**
 * Generic Order class that supports different data types
 * for order ID (T) and price (P).
 *
 * @param <T> the type of the order ID (e.g., Integer, String)
 * @param <P> the type of the price (e.g., Double, Integer)
 */
public class Order<T, P extends Number> {

    private T orderId;
    private String productName;
    private String category;   // e.g., "Food", "Electronics", "Service"
    private P price;

    // ── Constructor ──────────────────────────────────────────────────────────
    public Order(T orderId, String productName, String category, P price) {
        this.orderId = orderId;
        this.productName = productName;
        this.category = category;
        this.price = price;
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public T getOrderId()       { return orderId; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public P getPrice()         { return price; }

    // ── Display ──────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format(
            "Order{id=%-6s | product=%-20s | category=%-12s | price=%s}",
            orderId, productName, category, price
        );
    }
}
