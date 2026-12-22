/** Demo: two accounts, deposit/withdraw/transfer, printed statements. */
public class BankLedger {
    public static void main(String[] args) throws Exception {
        Account alice = new Account("Alice");
        Account bob = new Account("Bob");
        alice.deposit(25_000);          // $250.00
        alice.withdraw(1_250);          // coffee etc.
        alice.transferTo(bob, 10_000);  // $100.00
        System.out.println(alice.statement());
        System.out.println();
        System.out.println(bob.statement());
    }
}
