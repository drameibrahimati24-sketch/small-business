import java.util.List;

/**
 * Main demonstration class.
 *
 * Shows two repositories:
 *   1. Order<String, Double>  — Food & Electronics orders (String ID, Double price)
 *   2. Order<Integer, Integer> — Service orders           (Integer ID, Integer price)
 *
 * Generics ensure type-safety without duplicating any logic.
 */
public class Main {

    // ── Helper: section header ────────────────────────────────────────────────
    static void header(String title) {
        System.out.println("\n" + "=".repeat(65));
        System.out.println("  " + title);
        System.out.println("=".repeat(65));
    }

    // ── Main ─────────────────────────────────────────────────────────────────
    public static void main(String[] args) {

        /* ══════════════════════════════════════════════════════════════
         *  Repository 1 : Order<String, Double>
         *  Used for Food & Electronics (String-based ID, Double price)
         * ══════════════════════════════════════════════════════════════ */
        header("Repository 1 — Food & Electronics  (ID:String | Price:Double)");

        OrderRepository<String, Double> repo1 = new OrderRepository<>();

        // Food orders
        repo1.addOrder(new Order<>("F-001", "Grilled Salmon",      "Food",        18.99));
        repo1.addOrder(new Order<>("F-002", "Margherita Pizza",    "Food",        12.50));
        repo1.addOrder(new Order<>("F-003", "Wagyu Burger Deluxe", "Food",        24.75));

        // Electronics orders
        repo1.addOrder(new Order<>("E-001", "Wireless Headphones", "Electronics", 149.99));
        repo1.addOrder(new Order<>("E-002", "USB-C Hub 7-port",    "Electronics",  39.95));
        repo1.addOrder(new Order<>("E-003", "Mechanical Keyboard", "Electronics",  89.00));

        // Display all
        header("All Orders in Repository 1");
        repo1.displayAll();

        // Total & max
        List<Order<String, Double>> list1 = repo1.getAllOrders();
        double total1 = OrderRepository.calculateTotalPrice(list1);
        Order<String, Double> max1 = OrderRepository.findMostExpensive(list1);

        System.out.printf("%n  ► Total Price   : $%.2f%n", total1);
        System.out.println("  ► Most Expensive: " + max1);

        /* ══════════════════════════════════════════════════════════════
         *  Repository 2 : Order<Integer, Integer>
         *  Used for Services (Integer ID, Integer price)
         * ══════════════════════════════════════════════════════════════ */
        header("Repository 2 — Services  (ID:Integer | Price:Integer)");

        OrderRepository<Integer, Integer> repo2 = new OrderRepository<>();

        repo2.addOrder(new Order<>(1001, "Home Deep Cleaning",    "Service", 120));
        repo2.addOrder(new Order<>(1002, "AC Servicing & Refill", "Service", 85));
        repo2.addOrder(new Order<>(1003, "Plumbing Repair",       "Service", 200));
        repo2.addOrder(new Order<>(1004, "Electrical Wiring",     "Service", 350));
        repo2.addOrder(new Order<>(1005, "Lawn Mowing",           "Service",  45));

        // Display all
        header("All Orders in Repository 2");
        repo2.displayAll();

        // Total & max
        List<Order<Integer, Integer>> list2 = repo2.getAllOrders();
        double total2 = OrderRepository.calculateTotalPrice(list2);
        Order<Integer, Integer> max2 = OrderRepository.findMostExpensive(list2);

        System.out.printf("%n  ► Total Price   : $%.2f%n", total2);
        System.out.println("  ► Most Expensive: " + max2);

        /* ══════════════════════════════════════════════════════════════
         *  Combined summary across both repositories
         * ══════════════════════════════════════════════════════════════ */
        header("Grand Summary");
        System.out.printf("  Repo 1 orders  : %d%n", list1.size());
        System.out.printf("  Repo 1 total   : $%.2f%n", total1);
        System.out.printf("  Repo 2 orders  : %d%n", list2.size());
        System.out.printf("  Repo 2 total   : $%.2f%n", total2);
        System.out.printf("  Grand Total    : $%.2f%n", total1 + total2);
        System.out.println("=".repeat(65));
    }
}
