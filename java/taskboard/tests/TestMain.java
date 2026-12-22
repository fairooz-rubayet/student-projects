public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        TaskBoard board = new TaskBoard();
        board.addColumn("Todo", -1);
        board.addColumn("Doing", 2);
        long a = board.addCard("Todo", "first");
        long b = board.addCard("Todo", "second");
        long c = board.addCard("Todo", "third");

        board.moveCard(a, "Doing");
        board.moveCard(b, "Doing");
        check(board.cardsIn("Doing").equals(java.util.List.of("first", "second")), "cards in Doing in order");

        boolean threw = false;
        try { board.moveCard(c, "Doing"); } catch (IllegalStateException e) { threw = true; }
        check(threw && board.columnOf(c).equals("Todo"), "WIP limit blocks move, card stays");

        threw = false;
        try { board.addCard("Doing", "overflow"); } catch (IllegalStateException e) { threw = true; }
        check(threw, "WIP limit blocks add too");

        board.moveCard(a, "Todo"); // same-column move is a no-op path via Todo->Doing->Todo
        board.moveCard(a, "Doing");
        check(board.columnOf(a).equals("Doing"), "move back works after space frees");

        threw = false;
        try { board.moveCard(999, "Doing"); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "unknown card rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
