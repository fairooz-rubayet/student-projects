import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Weighted grade book.
 * Categories carry weights (percent, total ≤ 100). A category's percent is
 * earned/possible over its recorded assignments; the overall percent is the
 * weight-normalized average over categories that have at least one assignment.
 */
public class GradeBook {

    private record Assignment(String category, String name, double earned, double possible) {}

    private final Map<String, Double> weights = new LinkedHashMap<>();
    private final List<Assignment> assignments = new ArrayList<>();

    public void addCategory(String name, double weightPercent) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("category name required");
        if (weightPercent <= 0) throw new IllegalArgumentException("weight must be positive");
        double total = weights.values().stream().mapToDouble(Double::doubleValue).sum()
                + (weights.containsKey(name) ? 0 : weightPercent);
        if (total > 100.0 + 1e-9) throw new IllegalArgumentException("total weight would exceed 100%");
        weights.put(name, weightPercent);
    }

    public void addAssignment(String category, String name, double earned, double possible) {
        if (!weights.containsKey(category)) throw new IllegalArgumentException("unknown category: " + category);
        if (possible <= 0 || earned < 0 || earned > possible) {
            throw new IllegalArgumentException("invalid scores: " + earned + "/" + possible);
        }
        assignments.add(new Assignment(category, name, earned, possible));
    }

    private double[] totals(String category) {
        double earned = 0, possible = 0;
        for (Assignment a : assignments) {
            if (a.category().equals(category)) { earned += a.earned(); possible += a.possible(); }
        }
        return new double[]{earned, possible};
    }

    public boolean hasAssignments(String category) { return totals(category)[1] > 0; }

    public double categoryPercent(String category) {
        double[] t = totals(category);
        return t[1] == 0 ? 0.0 : t[0] / t[1] * 100.0;
    }

    public double overallPercent() {
        double weighted = 0, weightSum = 0;
        for (Map.Entry<String, Double> e : weights.entrySet()) {
            if (!hasAssignments(e.getKey())) continue;
            weighted += e.getValue() * categoryPercent(e.getKey());
            weightSum += e.getValue();
        }
        return weightSum == 0 ? 0.0 : weighted / weightSum;
    }

    public static String letterGrade(double percent) {
        if (percent >= 93) return "A+";
        if (percent >= 90) return "A";
        if (percent >= 87) return "A-";
        if (percent >= 83) return "B+";
        if (percent >= 80) return "B";
        if (percent >= 77) return "B-";
        if (percent >= 73) return "C+";
        if (percent >= 70) return "C";
        if (percent >= 67) return "C-";
        if (percent >= 63) return "D+";
        if (percent >= 60) return "D";
        return "F";
    }

    /**
     * Points needed on one future assignment (worth {@code possible} points)
     * in {@code category} to reach {@code targetOverall} percent.
     * Returns 0 if already guaranteed, or a value > possible if unreachable.
     */
    public double neededOnAssignment(String category, double possible, double targetOverall) {
        if (!weights.containsKey(category)) throw new IllegalArgumentException("unknown category: " + category);
        if (possible <= 0) throw new IllegalArgumentException("possible must be positive");
        double wc = weights.get(category);
        double otherWeighted = 0, otherWeights = 0;
        for (Map.Entry<String, Double> e : weights.entrySet()) {
            if (e.getKey().equals(category) || !hasAssignments(e.getKey())) continue;
            otherWeighted += e.getValue() * categoryPercent(e.getKey());
            otherWeights += e.getValue();
        }
        double totalWeight = otherWeights + wc;
        double requiredCatPct = (targetOverall * totalWeight - otherWeighted) / wc;
        double[] t = totals(category);
        double earnedNeeded = requiredCatPct / 100.0 * (t[1] + possible) - t[0];
        return Math.max(0.0, earnedNeeded);
    }
}
