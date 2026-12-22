public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        check(RomanNumerals.toRoman(4).equals("IV"), "4=IV");
        check(RomanNumerals.toRoman(9).equals("IX"), "9=IX");
        check(RomanNumerals.toRoman(49).equals("XLIX"), "49=XLIX");
        check(RomanNumerals.toRoman(1994).equals("MCMXCIV"), "1994=MCMXCIV");
        check(RomanNumerals.toRoman(3999).equals("MMMCMXCIX"), "3999 max");
        check(RomanNumerals.fromRoman("MCMXCIV") == 1994, "parse MCMXCIV");
        check(RomanNumerals.fromRoman("xiv") == 14, "lowercase accepted");

        boolean ok = true;
        for (int i = 1; i <= 3999; i++) {
            if (RomanNumerals.fromRoman(RomanNumerals.toRoman(i)) != i) { ok = false; break; }
        }
        check(ok, "roundtrip for all 1..3999");

        boolean threw = false;
        try { RomanNumerals.toRoman(0); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "0 rejected");
        threw = false;
        try { RomanNumerals.toRoman(4000); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "4000 rejected");
        threw = false;
        try { RomanNumerals.fromRoman("IIII"); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "non-canonical IIII rejected");
        threw = false;
        try { RomanNumerals.fromRoman("IC"); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "non-canonical IC rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
