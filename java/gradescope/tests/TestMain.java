public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    static boolean close(double a, double b) { return Math.abs(a - b) < 1e-9; }

    public static void main(String[] args) {
        GradeBook gb = new GradeBook();
        gb.addCategory("homework", 30);
        gb.addCategory("exams", 70);
        gb.addAssignment("homework", "hw1", 18, 20);
        gb.addAssignment("homework", "hw2", 22, 25);
        gb.addAssignment("exams", "midterm", 78, 100);

        check(close(gb.categoryPercent("homework"), 40.0 / 45.0 * 100), "category percent");
        double expected = (30 * (40.0 / 45.0 * 100) + 70 * 78.0) / 100.0;
        check(close(gb.overallPercent(), expected), "weighted overall: " + gb.overallPercent());

        check(GradeBook.letterGrade(93).equals("A+"), "93 -> A+");
        check(GradeBook.letterGrade(92.9).equals("A"), "92.9 -> A");
        check(GradeBook.letterGrade(87).equals("A-"), "87 -> A-");
        check(GradeBook.letterGrade(59.9).equals("F"), "59.9 -> F");

        // What-if: need 85 overall with a 100-point final in exams.
        double need = gb.neededOnAssignment("exams", 100, 85.0);
        double[] t = {78, 100};
        GradeBook copy = new GradeBook();
        copy.addCategory("homework", 30);
        copy.addCategory("exams", 70);
        copy.addAssignment("homework", "hw1", 18, 20);
        copy.addAssignment("homework", "hw2", 22, 25);
        copy.addAssignment("exams", "midterm", t[0], t[1]);
        copy.addAssignment("exams", "final", need, 100);
        check(Math.abs(copy.overallPercent() - 85.0) < 1e-6,
              "needed score actually reaches target: need=" + need + " overall=" + copy.overallPercent());

        boolean threw = false;
        try { gb.addAssignment("homework", "bad", 21, 20); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "earned > possible rejected");

        threw = false;
        try { gb.addCategory("extra", 1); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "weights over 100% rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
