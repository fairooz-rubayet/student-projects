/** Demo: weighted grade book with a what-if calculation. */
public class GradeScopeDemo {
    public static void main(String[] args) {
        GradeBook gb = new GradeBook();
        gb.addCategory("homework", 30);
        gb.addCategory("exams", 70);
        gb.addAssignment("homework", "hw1", 18, 20);
        gb.addAssignment("homework", "hw2", 22, 25);
        gb.addAssignment("exams", "midterm", 78, 100);
        double overall = gb.overallPercent();
        System.out.printf("homework: %.1f%%%n", gb.categoryPercent("homework"));
        System.out.printf("exams:    %.1f%%%n", gb.categoryPercent("exams"));
        System.out.printf("overall:  %.1f%% (%s)%n", overall, GradeBook.letterGrade(overall));
        double need = gb.neededOnAssignment("exams", 100, 85.0);
        System.out.printf("to reach 85%% overall you need %.1f/100 on the final exam%n", need);
    }
}
