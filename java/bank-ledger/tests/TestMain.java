public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) throws Exception {
        Account a = new Account("Alice");
        Account b = new Account("Bob");
        a.deposit(10_000);
        check(a.getBalanceCents() == 10_000, "deposit");

        a.withdraw(2_500);
        check(a.getBalanceCents() == 7_500, "withdraw");

        boolean threw = false;
        try { a.withdraw(99_999); } catch (Account.InsufficientFundsException e) { threw = true; }
        check(threw && a.getBalanceCents() == 7_500, "overdraft rejected, balance unchanged");

        a.transferTo(b, 5_000);
        check(a.getBalanceCents() == 2_500 && b.getBalanceCents() == 5_000, "transfer moves money");
        check(b.statement().contains("TRANSFER-IN"), "transfer recorded on receiver");
        check(a.statement().contains("TRANSFER-OUT"), "transfer recorded on sender");

        threw = false;
        try { a.transferTo(b, 10_000); } catch (Account.InsufficientFundsException e) { threw = true; }
        check(threw && a.getBalanceCents() == 2_500 && b.getBalanceCents() == 5_000,
              "failed transfer is atomic (neither balance changes)");

        boolean iae = false;
        try { a.deposit(0); } catch (IllegalArgumentException e) { iae = true; }
        check(iae, "non-positive deposit rejected");

        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
