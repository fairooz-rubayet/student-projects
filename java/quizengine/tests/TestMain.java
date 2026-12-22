import java.util.List;

public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    static QuizEngine.Question q(String text, int correct) {
        return new QuizEngine.Question(text, List.of("a", "b", "c"), correct);
    }

    public static void main(String[] args) {
        List<QuizEngine.Question> qs = List.of(q("q1", 1), q("q2", 0), q("q3", 2));
        QuizEngine quiz = new QuizEngine(qs, 42L);
        check(quiz.totalQuestions() == 3, "total questions");
        check(!quiz.submitAnswer(0) || quiz.currentIndex() == 1, "submit advances");

        QuizEngine fresh = new QuizEngine(qs);
        check(fresh.submitAnswer(1), "correct answer scored true");
        check(!fresh.submitAnswer(2), "wrong answer scored false");
        check(fresh.submitAnswer(2), "third correct");
        check(fresh.isComplete() && fresh.currentQuestion().isEmpty(), "complete at end");
        check(fresh.score() == 2 && fresh.answeredCount() == 3, "score tracking");
        check(Math.abs(fresh.percent() - 66.666) < 0.01, "percent 66.7");
        check(fresh.gradeLetter().equals("D"), "66.7% -> D");

        boolean threw = false;
        try { fresh.submitAnswer(0); } catch (IllegalStateException e) { threw = true; }
        check(threw, "submit after completion rejected");

        threw = false;
        try { new QuizEngine.Question("bad", List.of("only"), 0); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "question with <2 options rejected");

        QuizEngine shuffled = new QuizEngine(qs, 7L);
        QuizEngine shuffled2 = new QuizEngine(qs, 7L);
        check(shuffled.currentQuestion().get().text().equals(shuffled2.currentQuestion().get().text()),
              "same seed produces same order");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
