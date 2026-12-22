public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        InventorySystem inv = new InventorySystem();
        inv.addProduct("W1", "Widget", 999, 50);
        inv.addProduct("G1", "Gadget", 2499, 3);
        inv.ship("W1", 5);
        check(inv.stockOf("W1") == 45, "ship reduces stock");
        inv.receive("W1", 10);
        check(inv.stockOf("W1") == 55, "receive increases stock");

        boolean threw = false;
        try { inv.ship("G1", 4); } catch (IllegalStateException e) { threw = true; }
        check(threw && inv.stockOf("G1") == 3, "overship rejected, stock unchanged");

        check(inv.lowStock(5).equals(java.util.List.of("G1")), "low-stock alert lists G1 only");
        check(inv.totalValueCents() == 55L * 999 + 3L * 2499, "total valuation");

        threw = false;
        try { inv.addProduct("W1", "dupe", 1, 1); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "duplicate sku rejected");

        threw = false;
        try { inv.stockOf("NOPE"); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "unknown sku rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
