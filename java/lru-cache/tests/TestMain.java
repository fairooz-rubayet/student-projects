public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        LruCache<String, Integer> c = new LruCache<>(2);
        check(c.put("a", 1) == null, "put new returns null");
        c.put("b", 2);
        check(c.size() == 2, "fills to capacity");

        check(Integer.valueOf(1).equals(c.get("a")), "get a (refreshes recency)");
        c.put("c", 3); // b is now least-recently-used -> evicted
        check(!c.containsKey("b"), "b evicted after a was refreshed");
        check(c.size() == 2, "size stays at capacity");

        check(Integer.valueOf(3).equals(c.put("c", 33)), "put existing returns previous value");
        check(c.get("c") == 33, "value updated");

        boolean threw = false;
        try { new LruCache<>(0); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "zero capacity rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
