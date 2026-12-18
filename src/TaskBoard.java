import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Kanban board core with per-column WIP limits.
 * wipLimit of -1 means unlimited; otherwise a column may hold at most that
 * many cards, enforced on add and on moves between columns.
 */
public class TaskBoard {

    private record Card(long id, String title, String column) {}

    private final Map<String, Integer> columns = new LinkedHashMap<>(); // name -> wip limit (-1 = unlimited)
    private final Map<Long, Card> cards = new LinkedHashMap<>();
    private long nextId = 1;

    public void addColumn(String name, int wipLimit) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("column name required");
        if (columns.containsKey(name)) throw new IllegalArgumentException("column exists: " + name);
        if (wipLimit < -1) throw new IllegalArgumentException("wip limit must be -1 (unlimited) or >= 0");
        columns.put(name, wipLimit);
    }

    public long addCard(String column, String title) {
        requireColumn(column);
        if (title == null || title.isBlank()) throw new IllegalArgumentException("card title required");
        if (atLimit(column)) throw new IllegalStateException("WIP limit reached for column: " + column);
        long id = nextId++;
        cards.put(id, new Card(id, title, column));
        return id;
    }

    public void moveCard(long id, String toColumn) {
        requireColumn(toColumn);
        Card card = cards.get(id);
        if (card == null) throw new IllegalArgumentException("unknown card id: " + id);
        if (card.column().equals(toColumn)) return;
        if (atLimit(toColumn)) throw new IllegalStateException("WIP limit reached for column: " + toColumn);
        cards.put(id, new Card(id, card.title(), toColumn));
    }

    public List<String> cardsIn(String column) {
        requireColumn(column);
        List<String> out = new ArrayList<>();
        for (Card c : cards.values()) if (c.column().equals(column)) out.add(c.title());
        return out;
    }

    public String columnOf(long id) {
        Card c = cards.get(id);
        if (c == null) throw new IllegalArgumentException("unknown card id: " + id);
        return c.column();
    }

    private boolean atLimit(String column) {
        int limit = columns.get(column);
        if (limit < 0) return false;
        long count = cards.values().stream().filter(c -> c.column().equals(column)).count();
        return count >= limit;
    }

    private void requireColumn(String column) {
        if (!columns.containsKey(column)) throw new IllegalArgumentException("unknown column: " + column);
    }

    public static void main(String[] args) {
        TaskBoard board = new TaskBoard();
        board.addColumn("Todo", -1);
        board.addColumn("Doing", 2);
        board.addColumn("Done", -1);
        long a = board.addCard("Todo", "write tests");
        long b = board.addCard("Todo", "ship v1");
        board.moveCard(a, "Doing");
        board.moveCard(b, "Doing");
        System.out.println("Doing: " + board.cardsIn("Doing"));
        board.moveCard(a, "Done");
        System.out.println("Done: " + board.cardsIn("Done") + ", card " + a + " is in " + board.columnOf(a));
    }
}
