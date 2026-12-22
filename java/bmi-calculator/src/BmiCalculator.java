/** BMI, WHO categories, and Mifflin-St Jeor basal metabolic rate. */
public class BmiCalculator {

    public static double bmi(double weightKg, double heightM) {
        if (weightKg <= 0 || heightM <= 0) throw new IllegalArgumentException("weight and height must be positive");
        return weightKg / (heightM * heightM);
    }

    /** WHO adult categories. */
    public static String category(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25.0) return "Normal";
        if (bmi < 30.0) return "Overweight";
        return "Obese";
    }

    /** Mifflin-St Jeor BMR (kcal/day). sex: 'M' or 'F'. */
    public static double bmr(char sex, double weightKg, double heightCm, int ageYears) {
        if (weightKg <= 0 || heightCm <= 0 || ageYears < 0) {
            throw new IllegalArgumentException("invalid inputs");
        }
        double base = 10 * weightKg + 6.25 * heightCm - 5 * ageYears;
        return switch (Character.toUpperCase(sex)) {
            case 'M' -> base + 5;
            case 'F' -> base - 161;
            default -> throw new IllegalArgumentException("sex must be 'M' or 'F'");
        };
    }

    /** Weight range (kg) corresponding to BMI 18.5-24.9 for a height in metres. */
    public static double[] healthyWeightRangeKg(double heightM) {
        if (heightM <= 0) throw new IllegalArgumentException("height must be positive");
        return new double[]{18.5 * heightM * heightM, 24.9 * heightM * heightM};
    }

    public static void main(String[] args) {
        double bmi = bmi(70, 1.75);
        System.out.printf("70 kg @ 1.75 m: BMI %.1f (%s)%n", bmi, category(bmi));
        System.out.printf("BMR (M, 70kg, 175cm, 30y): %.0f kcal/day%n", bmr('M', 70, 175, 30));
        double[] range = healthyWeightRangeKg(1.75);
        System.out.printf("healthy weight range @1.75m: %.1f - %.1f kg%n", range[0], range[1]);
    }
}
