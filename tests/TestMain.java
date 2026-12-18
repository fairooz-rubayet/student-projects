public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        char[] b = TicTacToe.emptyBoard();
        TicTacToe.move(b, 0, 'X'); TicTacToe.move(b, 4, 'O'); TicTacToe.move(b, 1, 'X');
        check(TicTacToe.bestMove(b, 'O') == 2, "AI blocks the winning third cell");

        char[] win = TicTacToe.emptyBoard();
        TicTacToe.move(win, 0, 'X'); TicTacToe.move(win, 3, 'O');
        TicTacToe.move(win, 1, 'X'); TicTacToe.move(win, 4, 'O');
        check(TicTacToe.bestMove(win, 'X') == 2, "AI takes the winning move");

        char[] rowWin = {'X','X','X',' ','O',' ','O',' ',' '};
        check(TicTacToe.winner(rowWin) == 'X', "row win detected");
        char[] draw = {'X','O','X','X','O','O','O','X','X'};
        check(TicTacToe.winner(draw) == ' ' && TicTacToe.isTerminal(draw), "draw detected");

        // AI (O) never loses against a scripted naive X that takes the first free cell.
        char[] game = TicTacToe.emptyBoard();
        char turn = 'X';
        while (!TicTacToe.isTerminal(game)) {
            int mv = (turn == 'X') ? firstFree(game) : TicTacToe.bestMove(game, 'O');
            TicTacToe.move(game, mv, turn);
            turn = turn == 'X' ? 'O' : 'X';
        }
        check(TicTacToe.winner(game) != 'X', "minimax AI does not lose to naive play");

        boolean threw = false;
        try { TicTacToe.move(game, 0, 'X'); } catch (RuntimeException e) { threw = true; }
        check(threw, "move after game over rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }

    static int firstFree(char[] b) {
        for (int i = 0; i < 9; i++) if (b[i] == ' ') return i;
        return -1;
    }
}
