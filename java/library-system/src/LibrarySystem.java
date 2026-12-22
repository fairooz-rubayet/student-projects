import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Library circulation core: catalog, members, loans (14 days),
 * late fines at 50 cents/day. One active loan per (member, ISBN).
 */
public class LibrarySystem {

    public static final int LOAN_DAYS = 14;
    public static final long FINE_CENTS_PER_DAY = 50;

    private static class Book {
        final String title, author;
        int available;
        Book(String title, String author, int copies) {
            this.title = title; this.author = author; this.available = copies;
        }
    }

    private final Map<String, Book> catalog = new HashMap<>();
    private final Set<String> members = new HashSet<>();
    private final Map<String, Map<String, LocalDate>> loans = new HashMap<>(); // member -> isbn -> due

    public void registerBook(String isbn, String title, String author, int copies) {
        if (isbn == null || isbn.isBlank()) throw new IllegalArgumentException("isbn required");
        if (copies <= 0) throw new IllegalArgumentException("copies must be positive");
        if (catalog.containsKey(isbn)) throw new IllegalArgumentException("duplicate isbn: " + isbn);
        catalog.put(isbn, new Book(title, author, copies));
    }

    public void registerMember(String memberId) {
        if (memberId == null || memberId.isBlank()) throw new IllegalArgumentException("member id required");
        members.add(memberId);
    }

    /** @return due date (today + 14 days) */
    public LocalDate checkout(String isbn, String memberId, LocalDate today) {
        Book book = book(isbn);
        requireMember(memberId);
        Map<String, LocalDate> mine = loans.computeIfAbsent(memberId, k -> new HashMap<>());
        if (mine.containsKey(isbn)) throw new IllegalStateException("already on loan to this member");
        if (book.available <= 0) throw new IllegalStateException("no copies available for " + isbn);
        book.available--;
        LocalDate due = today.plusDays(LOAN_DAYS);
        mine.put(isbn, due);
        return due;
    }

    /** @return late fine in cents (0 when returned on time) */
    public long returnBook(String isbn, String memberId, LocalDate today) {
        Book book = book(isbn);
        requireMember(memberId);
        Map<String, LocalDate> mine = loans.getOrDefault(memberId, Map.of());
        LocalDate due = mine.remove(isbn);
        if (due == null) throw new IllegalStateException("no active loan of " + isbn + " for " + memberId);
        book.available++;
        long lateDays = Math.max(0, ChronoUnit.DAYS.between(due, today));
        return lateDays * FINE_CENTS_PER_DAY;
    }

    public int availableCopies(String isbn) { return book(isbn).available; }

    public boolean hasOnLoan(String memberId, String isbn) {
        return loans.getOrDefault(memberId, Map.of()).containsKey(isbn);
    }

    private Book book(String isbn) {
        Book b = catalog.get(isbn);
        if (b == null) throw new IllegalArgumentException("unknown isbn: " + isbn);
        return b;
    }

    private void requireMember(String memberId) {
        if (!members.contains(memberId)) throw new IllegalArgumentException("unknown member: " + memberId);
    }

    public static void main(String[] args) {
        LibrarySystem lib = new LibrarySystem();
        lib.registerBook("9780134685991", "Effective Java", "Joshua Bloch", 2);
        lib.registerMember("sam");
        LocalDate due = lib.checkout("9780134685991", "sam", LocalDate.of(2026, 1, 1));
        long fine = lib.returnBook("9780134685991", "sam", due.plusDays(3));
        System.out.println("due " + due + ", returned 3 days late, fine cents=" + fine);
    }
}
