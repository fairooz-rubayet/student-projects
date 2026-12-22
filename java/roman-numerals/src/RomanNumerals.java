import java.util.Map;

/** Strict int <-> Roman numeral conversion for 1..3999. */
public class RomanNumerals {

    private static final int[] VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
    private static final Map<Character, Integer> SINGLE = Map.of(
            'I', 1, 'V', 5, 'X', 10, 'L', 50, 'C', 100, 'D', 500, 'M', 1000);

    public static String toRoman(int value) {
        if (value < 1 || value > 3999) throw new IllegalArgumentException("range is 1..3999: " + value);
        StringBuilder out = new StringBuilder();
        int v = value;
        for (int i = 0; i < VALUES.length; i++) {
            while (v >= VALUES[i]) { out.append(SYMBOLS[i]); v -= VALUES[i]; }
        }
        return out.toString();
    }

    /** Strict: rejects non-canonical forms like "IIII" or "IC". */
    public static int fromRoman(String roman) {
        if (roman == null || roman.isBlank()) throw new IllegalArgumentException("empty numeral");
        String s = roman.trim().toUpperCase();
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            Integer cur = SINGLE.get(s.charAt(i));
            if (cur == null) throw new IllegalArgumentException("invalid symbol: " + s.charAt(i));
            Integer next = i + 1 < s.length() ? SINGLE.get(s.charAt(i + 1)) : 0;
            if (next == null) throw new IllegalArgumentException("invalid symbol: " + s.charAt(i + 1));
            total += (next > cur) ? -cur : cur;
        }
        if (total < 1 || total > 3999 || !toRoman(total).equals(s)) {
            throw new IllegalArgumentException("non-canonical Roman numeral: " + roman);
        }
        return total;
    }

    public static void main(String[] args) {
        for (int n : new int[]{4, 9, 49, 1994, 2026}) {
            String r = toRoman(n);
            System.out.println(n + " = " + r + " -> " + fromRoman(r));
        }
    }
}
