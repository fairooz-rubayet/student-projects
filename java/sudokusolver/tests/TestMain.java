public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    static int[][] copy(int[][] b) {
        int[][] out = new int[9][9];
        for (int i = 0; i < 9; i++) out[i] = b[i].clone();
        return out;
    }

    static boolean fullyValid(int[][] b) {
        for (int i = 0; i < 9; i++) {
            boolean[] row = new boolean[10], col = new boolean[10], box = new boolean[10];
            for (int j = 0; j < 9; j++) {
                int rv = b[i][j];
                int cv = b[j][i];
                int br = 3 * (i / 3) + j / 3;
                int bc = 3 * (i % 3) + j % 3;
                int bv = b[br][bc];
                if (rv < 1 || rv > 9 || row[rv]) return false;
                if (cv < 1 || cv > 9 || col[cv]) return false;
                if (bv < 1 || bv > 9 || box[bv]) return false;
                row[rv] = true;
                col[cv] = true;
                box[bv] = true;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] puzzle = {
            {5,3,0,0,7,0,0,0,0}, {6,0,0,1,9,5,0,0,0}, {0,9,8,0,0,0,0,6,0},
            {8,0,0,0,6,0,0,0,3}, {4,0,0,8,0,3,0,0,1}, {7,0,0,0,2,0,0,0,6},
            {0,6,0,0,0,0,2,8,0}, {0,0,0,4,1,9,0,0,5}, {0,0,0,0,8,0,0,7,9}};
        int[][] work = copy(puzzle);
        check(SudokuSolver.solve(work), "classic puzzle solvable");
        check(fullyValid(work), "solution is a valid completed grid");
        check(work[0][2] == 4 && work[0][3] == 6, "known solution cells (row1 = 534678912)");

        int[][] bad = copy(puzzle);
        bad[0][2] = 5; // duplicates the 5 in row 0
        check(!SudokuSolver.solve(bad), "contradictory puzzle has no solution");

        int[][] gen = SudokuSolver.generate(42, 40);
        int givens = 0;
        for (int[] row : gen) for (int v : row) if (v != 0) givens++;
        check(givens == 41, "generator blanks 40 cells, givens=" + givens);
        int[][] genCopy = copy(gen);
        check(SudokuSolver.solve(genCopy), "generated puzzle is solvable");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
