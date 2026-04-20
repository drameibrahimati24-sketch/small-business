import java.util.ArrayList;
import java.util.List;

/**
 * Generic OrderRepository that stores and manages a collection of orders.
 *
 * @param <T> the type of the order ID
 * @param <P> the type of the price (must extend Number)
 */
public class OrderRepository<T, P extends Number> {

    private List<Order<T, P>> orders = new ArrayList<>();

    // ── CRUD Operations ──────────────────────────────────────────────────────

    /** Add a single order to the repository. */
    public void addOrder(Order<T, P> order) {
        orders.add(order);
        System.out.println("✔ Added: " + order);
    }

    /** Return all stored orders (unmodifiable view). */
    public List<Order<T, P>> getAllOrders() {
        return orders;
    }

    /** Display every order in the repository. */
    public void displayAll() {
        if (orders.isEmpty()) {
            System.out.println("  (no orders)");
            return;
        }
        for (Order<T, P> o : orders) {
            System.out.println("  " + o);
        }
    }

    // ── Generic Utility Methods ──────────────────────────────────────────────

    /**
     * Calculate the total price of every order in a given list.
     * Works for any Number subtype (Double, Integer, Long, …).
     *
     * @param <T2> order-ID type
     * @param <P2> price type (must extend Number)
     * @param list the list of orders to sum
     * @return total price as a double
     */
    public static <T2, P2 extends Number> double calculateTotalPrice(List<Order<T2, P2>> list) {
        double total = 0.0;
        for (Order<T2, P2> order : list) {
            total += order.getPrice().doubleValue();
        }
        return total;
    }

    /**
     * Find the most expensive order in a given list.
     *
     * @param <T2> order-ID type
     * @param <P2> price type (must extend Number)
     * @param list the list of orders to search
     * @return the Order with the highest price, or null if the list is empty
     */
    public static <T2, P2 extends Number> Order<T2, P2> findMostExpensive(List<Order<T2, P2>> list) {
        if (list == null || list.isEmpty()) return null;

        Order<T2, P2> maxOrder = list.get(0);
        for (Order<T2, P2> order : list) {
            if (order.getPrice().doubleValue() > maxOrder.getPrice().doubleValue()) {
                maxOrder = order;
            }
        }
        return maxOrder;
    }
}
