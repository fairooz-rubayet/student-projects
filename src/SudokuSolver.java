import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Sudoku solver (backtracking) and puzzle generator. Boards are int[9][9], 0 = empty. */
public class SudokuSolver {

    public static boolean solve(int[][] board) {
        int[] empty = findEmpty(board);
        if (empty == null) return true;
        int r = empty[0], c = empty[1];
        for (int d = 1; d <= 9; d++) {
            if (isSafe(board, r, c, d)) {
                board[r][c] = d;
                if (solve(board)) return true;
                board[r][c] = 0;
            }
        }
        return false;
    }

    /** Generate a puzzle by solving an empty board (seeded), then blanking cells.
     *  The returned puzzle is guaranteed solvable (a solution exists);
     *  uniqueness of the solution is NOT guaranteed. */
    public static int[][] generate(long seed, int removals) {
        int[][] board = new int[9][9];
        Random rnd = new Random(seed);
        fillRandom(board, rnd);
        List<int[]> cells = new ArrayList<>();
        for (int r = 0; r < 9; r++) for (int c = 0; c < 9; c++) cells.add(new int[]{r, c});
        Collections.shuffle(cells, rnd);
        for (int i = 0; i < Math.min(removals, 81); i++) {
            int[] cell = cells.get(i);
            board[cell[0]][cell[1]] = 0;
        }
        return board;
    }

    private static boolean fillRandom(int[][] board, Random rnd) {
        int[] empty = findEmpty(board);
        if (empty == null) return true;
        List<Integer> digits = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9));
        Collections.shuffle(digits, rnd);
        for (int d : digits) {
            if (isSafe(board, empty[0], empty[1], d)) {
                board[empty[0]][empty[1]] = d;
                if (fillRandom(board, rnd)) return true;
                board[empty[0]][empty[1]] = 0;
            }
        }
        return false;
    }

    static boolean isSafe(int[][] b, int row, int col, int d) {
        for (int i = 0; i < 9; i++) {
            if (b[row][i] == d || b[i][col] == d) return false;
            if (b[row - row % 3 + i / 3][col - col % 3 + i % 3] == d) return false;
        }
        return true;
    }

    private static int[] findEmpty(int[][] b) {
        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++)
                if (b[r][c] == 0) return new int[]{r, c};
        return null;
    }

    public static String render(int[][] board) {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                sb.append(board[r][c] == 0 ? '.' : (char) ('0' + board[r][c]));
                if (c == 8) sb.append('\n');
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        int[][] puzzle = {
            {5,3,0,0,7,0,0,0,0}, {6,0,0,1,9,5,0,0,0}, {0,9,8,0,0,0,0,6,0},
            {8,0,0,0,6,0,0,0,3}, {4,0,0,8,0,3,0,0,1}, {7,0,0,0,2,0,0,0,6},
            {0,6,0,0,0,0,2,8,0}, {0,0,0,4,1,9,0,0,5}, {0,0,0,0,8,0,0,7,9}};
        System.out.println(solve(puzzle) ? render(puzzle) : "no solution");
    }
}
