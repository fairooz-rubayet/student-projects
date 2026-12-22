public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    static boolean eq(double[][] a, double[][] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[i].length; j++)
                if (Math.abs(a[i][j] - b[i][j]) > 1e-9) return false;
        return true;
    }

    public static void main(String[] args) {
        double[][] a = {{1, 2}, {3, 4}};
        double[][] b = {{5, 6}, {7, 8}};
        check(eq(MatrixOps.add(a, b), new double[][]{{6, 8}, {10, 12}}), "add");
        check(eq(MatrixOps.multiply(a, b), new double[][]{{19, 22}, {43, 50}}), "multiply");
        check(eq(MatrixOps.transpose(a), new double[][]{{1, 3}, {2, 4}}), "transpose");
        check(eq(MatrixOps.multiply(a, MatrixOps.identity(2)), a), "A * I = A");
        check(Math.abs(MatrixOps.determinant(a) - (-2.0)) < 1e-9, "det [[1,2],[3,4]] = -2");
        check(Math.abs(MatrixOps.determinant(new double[][]{{6,1,1},{4,-2,5},{2,8,7}}) - (-306.0)) < 1e-6,
              "3x3 determinant = -306");
        check(Math.abs(MatrixOps.determinant(new double[][]{{1,2},{2,4}})) < 1e-9, "singular det = 0");

        boolean threw = false;
        try { MatrixOps.add(a, new double[][]{{1}}); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "dimension mismatch rejected");
        threw = false;
        try { MatrixOps.determinant(new double[][]{{1,2,3},{4,5,6}}); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "non-square determinant rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
