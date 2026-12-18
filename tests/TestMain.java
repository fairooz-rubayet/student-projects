public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        check(CaesarCipher.shift("hello", 3).equals("khoor"), "shift +3");
        check(CaesarCipher.shift("Khoor", -3).equals("Hello"), "shift -3 preserves case");
        check(CaesarCipher.shift("abc xyz!", 26).equals("abc xyz!"), "shift 26 is identity");
        check(CaesarCipher.shift("zebra", 1).equals("afcsb"), "wrap z->a");

        String plain = "the quick brown fox jumps over the lazy dog and then runs away into the forest";
        String cipher = CaesarCipher.shift(plain, 11);
        CaesarCipher.CrackResult best = CaesarCipher.crack(cipher).get(0);
        check(best.shift() == 11, "cracker finds shift 11");
        check(best.plainText().equals(plain), "cracker recovers plaintext");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
