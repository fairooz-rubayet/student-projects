import java.time.LocalDate;

public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        LibrarySystem lib = new LibrarySystem();
        lib.registerBook("9780134685991", "Effective Java", "Joshua Bloch", 2);
        lib.registerMember("sam");
        lib.registerMember("kim");
        LocalDate start = LocalDate.of(2026, 1, 1);

        LocalDate due = lib.checkout("9780134685991", "sam", start);
        check(due.equals(start.plusDays(14)), "due date = checkout + 14 days");
        check(lib.availableCopies("9780134685991") == 1, "copy count decremented");
        check(lib.hasOnLoan("sam", "9780134685991"), "loan recorded");

        boolean threw = false;
        try { lib.checkout("9780134685991", "sam", start); } catch (IllegalStateException e) { threw = true; }
        check(threw, "double checkout of same ISBN by same member rejected");

        long fine = lib.returnBook("9780134685991", "sam", due.plusDays(3));
        check(fine == 150, "3 days late = 150 cents fine, got " + fine);
        check(lib.availableCopies("9780134685991") == 2, "copy back on shelf");

        lib.checkout("9780134685991", "kim", start);
        long onTime = lib.returnBook("9780134685991", "kim", start.plusDays(10));
        check(onTime == 0, "on-time return has no fine");

        threw = false;
        try { lib.returnBook("9780134685991", "kim", start); } catch (IllegalStateException e) { threw = true; }
        check(threw, "return without loan rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
