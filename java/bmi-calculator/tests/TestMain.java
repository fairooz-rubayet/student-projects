public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    static boolean close(double a, double b) { return Math.abs(a - b) < 1e-9; }

    public static void main(String[] args) {
        check(close(BmiCalculator.bmi(70, 1.75), 70 / (1.75 * 1.75)), "bmi formula");
        check(BmiCalculator.category(18.4).equals("Underweight"), "18.4 underweight");
        check(BmiCalculator.category(18.5).equals("Normal"), "18.5 normal boundary");
        check(BmiCalculator.category(24.9).equals("Normal"), "24.9 normal boundary");
        check(BmiCalculator.category(25.0).equals("Overweight"), "25 overweight boundary");
        check(BmiCalculator.category(30.0).equals("Obese"), "30 obese boundary");
        check(close(BmiCalculator.bmr('M', 70, 175, 30), 10 * 70 + 6.25 * 175 - 5 * 30 + 5), "BMR male");
        check(close(BmiCalculator.bmr('f', 60, 165, 30), 10 * 60 + 6.25 * 165 - 5 * 30 - 161), "BMR female");
        double[] range = BmiCalculator.healthyWeightRangeKg(1.75);
        check(close(range[0], 18.5 * 1.75 * 1.75) && close(range[1], 24.9 * 1.75 * 1.75), "healthy range");

        boolean threw = false;
        try { BmiCalculator.bmi(0, 1.7); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "zero weight rejected");
        threw = false;
        try { BmiCalculator.bmr('X', 70, 175, 30); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "invalid sex rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
