import java.util.ArrayList;
import java.util.List;

/** Fixed-rate loan amortization: monthly payment and full schedule. */
public class LoanAmortizer {

    public record Row(int month, double payment, double interest, double principalPaid, double balance) {}

    public static double monthlyPayment(double principal, double annualRatePercent, int months) {
        validate(principal, months);
        if (annualRatePercent < 0) throw new IllegalArgumentException("rate cannot be negative");
        double r = annualRatePercent / 100.0 / 12.0;
        if (r == 0) return principal / months;
        return principal * r / (1 - Math.pow(1 + r, -months));
    }

    public static List<Row> schedule(double principal, double annualRatePercent, int months, double extraMonthly) {
        validate(principal, months);
        if (extraMonthly < 0) throw new IllegalArgumentException("extra payment cannot be negative");
        double r = annualRatePercent / 100.0 / 12.0;
        double base = monthlyPayment(principal, annualRatePercent, months);
        List<Row> rows = new ArrayList<>();
        double balance = principal;
        for (int m = 1; m <= months && balance > 0; m++) {
            double interest = balance * r;
            double payment = Math.min(base + extraMonthly, balance + interest);
            double principalPaid = payment - interest;
            balance -= principalPaid;
            if (balance < 0.005) balance = 0;
            rows.add(new Row(m, payment, interest, principalPaid, balance));
        }
        return rows;
    }

    public static double totalInterest(List<Row> rows) {
        return rows.stream().mapToDouble(Row::interest).sum();
    }

    private static void validate(double principal, int months) {
        if (principal <= 0) throw new IllegalArgumentException("principal must be positive");
        if (months <= 0) throw new IllegalArgumentException("months must be positive");
    }

    public static void main(String[] args) {
        double p = 200_000, rate = 6.5;
        int months = 360;
        System.out.printf("principal $%.2f rate %.2f%% months %d%n", p, rate, months);
        System.out.printf("monthly payment: $%.2f%n", monthlyPayment(p, rate, months));
        var rows = schedule(p, rate, months, 0);
        System.out.printf("months to pay off: %d, total interest: $%.2f%n", rows.size(), totalInterest(rows));
        var fast = schedule(p, rate, months, 200);
        System.out.printf("with +$200/mo: %d months, total interest $%.2f%n", fast.size(), totalInterest(fast));
    }
}
