public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        double pmt = LoanAmortizer.monthlyPayment(200_000, 6.5, 360);
        check(Math.abs(pmt - 1264.14) < 0.01, "standard mortgage payment ~1264.14, got " + pmt);
        check(Math.abs(LoanAmortizer.monthlyPayment(1200, 0, 12) - 100.0) < 1e-9, "zero-rate loan");

        var rows = LoanAmortizer.schedule(200_000, 6.5, 360, 0);
        check(rows.size() == 360, "full schedule length 360");
        check(rows.get(359).balance() == 0.0, "schedule ends at zero balance");
        double principalSum = rows.stream().mapToDouble(LoanAmortizer.Row::principalPaid).sum();
        check(Math.abs(principalSum - 200_000) < 0.01, "principal parts sum to loan amount");

        var fast = LoanAmortizer.schedule(200_000, 6.5, 360, 200);
        check(fast.size() < rows.size(), "extra monthly payment shortens the loan");
        check(LoanAmortizer.totalInterest(fast) < LoanAmortizer.totalInterest(rows), "extra payment saves interest");

        boolean threw = false;
        try { LoanAmortizer.monthlyPayment(-5, 6.5, 360); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "negative principal rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
