import java.util.Arrays;

/** Dense matrix operations on double[][]: add, multiply, transpose, determinant. */
public class MatrixOps {

    public static double[][] add(double[][] a, double[][] b) {
        requireRectangular(a, "a");
        requireRectangular(b, "b");
        if (a.length != b.length || a[0].length != b[0].length) {
            throw new IllegalArgumentException("dimension mismatch for add");
        }
        double[][] out = new double[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++) out[i][j] = a[i][j] + b[i][j];
        return out;
    }

    public static double[][] multiply(double[][] a, double[][] b) {
        requireRectangular(a, "a");
        requireRectangular(b, "b");
        if (a[0].length != b.length) throw new IllegalArgumentException("inner dimensions must match");
        double[][] out = new double[a.length][b[0].length];
        for (int i = 0; i < a.length; i++)
            for (int k = 0; k < b.length; k++)
                for (int j = 0; j < b[0].length; j++) out[i][j] += a[i][k] * b[k][j];
        return out;
    }

    public static double[][] transpose(double[][] a) {
        requireRectangular(a, "a");
        double[][] out = new double[a[0].length][a.length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++) out[j][i] = a[i][j];
        return out;
    }

    public static double[][] identity(int n) {
        if (n <= 0) throw new IllegalArgumentException("n must be positive");
        double[][] out = new double[n][n];
        for (int i = 0; i < n; i++) out[i][i] = 1.0;
        return out;
    }

    /** Determinant via Gaussian elimination with partial pivoting. */
    public static double determinant(double[][] a) {
        requireRectangular(a, "a");
        if (a.length != a[0].length) throw new IllegalArgumentException("determinant needs a square matrix");
        int n = a.length;
        double[][] m = new double[n][];
        for (int i = 0; i < n; i++) m[i] = a[i].clone();
        double det = 1.0;
        for (int col = 0; col < n; col++) {
            int pivot = col;
            for (int r = col + 1; r < n; r++)
                if (Math.abs(m[r][col]) > Math.abs(m[pivot][col])) pivot = r;
            if (Math.abs(m[pivot][col]) < 1e-12) return 0.0;
            if (pivot != col) {
                double[] tmp = m[col]; m[col] = m[pivot]; m[pivot] = tmp;
                det = -det;
            }
            det *= m[col][col];
            for (int r = col + 1; r < n; r++) {
                double factor = m[r][col] / m[col][col];
                for (int c = col; c < n; c++) m[r][c] -= factor * m[col][c];
            }
        }
        return det;
    }

    private static void requireRectangular(double[][] a, String name) {
        if (a == null || a.length == 0 || a[0] == null || a[0].length == 0) {
            throw new IllegalArgumentException(name + " must be a non-empty matrix");
        }
        for (double[] row : a) {
            if (row == null || row.length != a[0].length) {
                throw new IllegalArgumentException(name + " must be rectangular (jagged row found)");
            }
        }
    }

    public static void main(String[] args) {
        double[][] a = {{1, 2}, {3, 4}};
        double[][] b = {{5, 6}, {7, 8}};
        System.out.println("A*B = " + Arrays.deepToString(multiply(a, b)));
        System.out.println("det(A) = " + determinant(a));
        System.out.println("A^T = " + Arrays.deepToString(transpose(a)));
    }
}
