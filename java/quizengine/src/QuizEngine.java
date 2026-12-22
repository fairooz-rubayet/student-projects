import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Random;

/** Sequential quiz engine: optional seeded shuffle, one answer per question, scoring. */
public class QuizEngine {

    public record Question(String text, List<String> options, int correctIndex) {
        public Question {
            if (text == null || text.isBlank()) throw new IllegalArgumentException("question text required");
            if (options == null || options.size() < 2) throw new IllegalArgumentException("need at least 2 options");
            if (correctIndex < 0 || correctIndex >= options.size()) {
                throw new IllegalArgumentException("correctIndex out of range");
            }
            options = List.copyOf(options);
        }
    }

    private final List<Question> questions;
    private int index = 0;
    private int correct = 0;
    private int answered = 0;

    public QuizEngine(List<Question> questions) {
        this(questions, null);
    }

    public QuizEngine(List<Question> questions, Long shuffleSeed) {
        if (questions == null || questions.isEmpty()) throw new IllegalArgumentException("questions required");
        this.questions = new ArrayList<>(questions);
        if (shuffleSeed != null) Collections.shuffle(this.questions, new Random(shuffleSeed));
    }

    public int totalQuestions() { return questions.size(); }
    public int currentIndex() { return index; }
    public boolean isComplete() { return index >= questions.size(); }

    public Optional<Question> currentQuestion() {
        return isComplete() ? Optional.empty() : Optional.of(questions.get(index));
    }

    /** @return true if the submitted choice was correct */
    public boolean submitAnswer(int choice) {
        if (isComplete()) throw new IllegalStateException("quiz already complete");
        Question q = questions.get(index);
        if (choice < 0 || choice >= q.options().size()) {
            throw new IllegalArgumentException("choice out of range: " + choice);
        }
        boolean ok = choice == q.correctIndex();
        if (ok) correct++;
        answered++;
        index++;
        return ok;
    }

    public int score() { return correct; }
    public int answeredCount() { return answered; }

    public double percent() {
        return answered == 0 ? 0.0 : correct * 100.0 / answered;
    }

    public String gradeLetter() {
        double p = percent();
        if (p >= 90) return "A";
        if (p >= 80) return "B";
        if (p >= 70) return "C";
        if (p >= 60) return "D";
        return "F";
    }

    public static void main(String[] args) {
        QuizEngine quiz = new QuizEngine(List.of(
            new Question("Capital of France?", List.of("London", "Paris", "Rome"), 1),
            new Question("2 + 2 = ?", List.of("3", "4", "5"), 1),
            new Question("Water is made of H and …?", List.of("C", "O", "N"), 1)));
        boolean[] answers = {true, false, true};
        int[] picks = {1, 0, 1};
        for (int pick : picks) System.out.println("answer correct = " + quiz.submitAnswer(pick));
        System.out.printf("score %d/%d = %.0f%% (%s)%n", quiz.score(), quiz.answeredCount(), quiz.percent(), quiz.gradeLetter());
    }
}
