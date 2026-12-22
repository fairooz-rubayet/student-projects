import java.util.Arrays;

/**
 * Tic-tac-toe engine with an unbeatable minimax AI.
 * Board is char[9] (row-major), cells are 'X', 'O', or ' ' (empty).
 */
public class TicTacToe {

    private static final int[][] LINES = {
        {0,1,2},{3,4,5},{6,7,8}, {0,3,6},{1,4,7},{2,5,8}, {0,4,8},{2,4,6}
    };

    public static char[] emptyBoard() {
        char[] b = new char[9];
        Arrays.fill(b, ' ');
        return b;
    }

    /** @return 'X' or 'O' if that player has a line, else ' ' */
    public static char winner(char[] b) {
        for (int[] line : LINES) {
            char c = b[line[0]];
            if (c != ' ' && c == b[line[1]] && c == b[line[2]]) return c;
        }
        return ' ';
    }

    public static boolean isFull(char[] b) {
        for (char c : b) if (c == ' ') return false;
        return true;
    }

    public static boolean isTerminal(char[] b) { return winner(b) != ' ' || isFull(b); }

    public static void move(char[] b, int idx, char player) {
        if (idx < 0 || idx > 8) throw new IllegalArgumentException("index out of range: " + idx);
        if (player != 'X' && player != 'O') throw new IllegalArgumentException("player must be X or O");
        if (b[idx] != ' ') throw new IllegalStateException("cell " + idx + " already taken");
        if (isTerminal(b)) throw new IllegalStateException("game already over");
        b[idx] = player;
    }

    /** Minimax best move for {@code player} (assumes opponent plays optimally too). */
    public static int bestMove(char[] board, char player) {
        if (isTerminal(board)) return -1;
        int bestScore = Integer.MIN_VALUE, bestIdx = -1;
        for (int i = 0; i < 9; i++) {
            if (board[i] != ' ') continue;
            board[i] = player;
            int score = minimax(board, other(player), player);
            board[i] = ' ';
            if (score > bestScore) { bestScore = score; bestIdx = i; }
        }
        return bestIdx;
    }

    private static int minimax(char[] b, char turn, char perspective) {
        char w = winner(b);
        if (w == perspective) return 1;
        if (w != ' ') return -1;
        if (isFull(b)) return 0;
        int best = (turn == perspective) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        for (int i = 0; i < 9; i++) {
            if (b[i] != ' ') continue;
            b[i] = turn;
            int s = minimax(b, other(turn), perspective);
            b[i] = ' ';
            best = (turn == perspective) ? Math.max(best, s) : Math.min(best, s);
        }
        return best;
    }

    private static char other(char p) { return p == 'X' ? 'O' : 'X'; }

    public static void main(String[] args) {
        char[] b = emptyBoard();
        move(b, 0, 'X'); move(b, 4, 'O'); move(b, 1, 'X'); // O to move must block 2
        int block = bestMove(b, 'O');
        System.out.println("O should block at index 2, bestMove=" + block);
        move(b, block, 'O');
        System.out.println(Arrays.toString(b) + " winner=" + winner(b));
    }
}
