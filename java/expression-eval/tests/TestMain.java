public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    static boolean close(double a, double b) { return Math.abs(a - b) < 1e-9; }

    public static void main(String[] args) {
        check(close(ExpressionEval.eval("2+3*4"), 14), "precedence * over +");
        check(close(ExpressionEval.eval("(2+3)*4"), 20), "parentheses");
        check(close(ExpressionEval.eval("2^3^2"), 512), "power is right-associative");
        check(close(ExpressionEval.eval("-3+5"), 2), "unary minus at start");
        check(close(ExpressionEval.eval("2*-3"), -6), "unary minus after operator");
        check(close(ExpressionEval.eval("10/4"), 2.5), "division");
        check(close(ExpressionEval.eval("10%3"), 1), "modulo");
        check(close(ExpressionEval.eval(" 1 + 2 * ( 3 + 4 ) "), 15), "whitespace + nesting");
        check(close(ExpressionEval.eval("-(2+3)"), -5), "unary minus before parens");

        boolean arith = false;
        try { ExpressionEval.eval("1/0"); } catch (ArithmeticException e) { arith = true; }
        check(arith, "division by zero -> ArithmeticException");

        boolean bad = false;
        try { ExpressionEval.eval("(2+3"); } catch (IllegalArgumentException e) { bad = true; }
        check(bad, "unbalanced parens rejected");

        bad = false;
        try { ExpressionEval.eval("2+"); } catch (IllegalArgumentException e) { bad = true; }
        check(bad, "trailing operator rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
