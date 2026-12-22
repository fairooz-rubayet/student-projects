import java.util.ArrayList;
import java.util.List;

/**
 * A bank account with an immutable transaction log.
 * Money is handled as integer cents (long), never floating point.
 */
public class Account {

    public static class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String message) { super(message); }
    }

    private final String owner;
    private long balanceCents;
    private long sequence = 0;
    private final List<String> log = new ArrayList<>();

    public Account(String owner) {
        if (owner == null || owner.isBlank()) throw new IllegalArgumentException("owner required");
        this.owner = owner;
    }

    public String getOwner() { return owner; }
    public long getBalanceCents() { return balanceCents; }

    public void deposit(long cents) {
        requirePositive(cents);
        balanceCents += cents;
        record("DEPOSIT", cents);
    }

    public void withdraw(long cents) throws InsufficientFundsException {
        requirePositive(cents);
        if (cents > balanceCents) {
            throw new InsufficientFundsException(
                owner + " has " + fmt(balanceCents) + ", cannot withdraw " + fmt(cents));
        }
        balanceCents -= cents;
        record("WITHDRAW", -cents);
    }

    /** Validates everything before mutating either account (no partial transfer). */
    public void transferTo(Account other, long cents) throws InsufficientFundsException {
        requirePositive(cents);
        if (other == null || other == this) throw new IllegalArgumentException("invalid target account");
        if (cents > balanceCents) {
            throw new InsufficientFundsException(
                owner + " has " + fmt(balanceCents) + ", cannot transfer " + fmt(cents));
        }
        this.balanceCents -= cents;
        this.record("TRANSFER-OUT to " + other.owner, -cents);
        other.balanceCents += cents;
        other.record("TRANSFER-IN from " + this.owner, cents);
    }

    public String statement() {
        StringBuilder sb = new StringBuilder();
        sb.append("Statement for ").append(owner).append("\n");
        for (String line : log) sb.append("  ").append(line).append("\n");
        sb.append("  BALANCE ").append(fmt(balanceCents));
        return sb.toString();
    }

    private void record(String kind, long signedCents) {
        sequence++;
        log.add(String.format("#%d %s %s -> %s", sequence, kind,
                (signedCents >= 0 ? "+" : "-") + fmt(Math.abs(signedCents)), fmt(balanceCents)));
    }

    private static void requirePositive(long cents) {
        if (cents <= 0) throw new IllegalArgumentException("amount must be positive: " + cents);
    }

    static String fmt(long cents) {
        return String.format("$%d.%02d", cents / 100, Math.abs(cents % 100));
    }
}
