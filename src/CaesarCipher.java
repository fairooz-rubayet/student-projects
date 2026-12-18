import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Caesar shift cipher with a chi-squared frequency-analysis cracker. */
public class CaesarCipher {

    private static final double[] ENGLISH_FREQ = {
        0.0817, 0.0149, 0.0278, 0.0425, 0.1270, 0.0223, 0.0202, 0.0609, 0.0697,
        0.0015, 0.0077, 0.0403, 0.0241, 0.0675, 0.0751, 0.0193, 0.0010, 0.0599,
        0.0633, 0.0906, 0.0276, 0.0098, 0.0236, 0.0015, 0.0197, 0.0007
    };

    public record CrackResult(int shift, double score, String plainText) {}

    public static String shift(String text, int n) {
        int s = Math.floorMod(n, 26);
        StringBuilder out = new StringBuilder(text.length());
        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') out.append((char) ('a' + (c - 'a' + s) % 26));
            else if (c >= 'A' && c <= 'Z') out.append((char) ('A' + (c - 'A' + s) % 26));
            else out.append(c);
        }
        return out.toString();
    }

    /** Try all 25 shifts, score each by chi-squared distance from English. */
    public static List<CrackResult> crack(String cipherText) {
        List<CrackResult> results = new ArrayList<>();
        for (int s = 0; s < 26; s++) {
            String plain = shift(cipherText, -s);
            results.add(new CrackResult(s, chiSquared(plain), plain));
        }
        results.sort(Comparator.comparingDouble(CrackResult::score));
        return results;
    }

    private static double chiSquared(String text) {
        long[] counts = new long[26];
        long total = 0;
        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') { counts[c - 'a']++; total++; }
            else if (c >= 'A' && c <= 'Z') { counts[c - 'A']++; total++; }
        }
        if (total == 0) return Double.MAX_VALUE;
        double score = 0;
        for (int i = 0; i < 26; i++) {
            double expected = ENGLISH_FREQ[i] * total;
            double diff = counts[i] - expected;
            score += diff * diff / expected;
        }
        return score;
    }

    public static void main(String[] args) {
        String secret = "meet me at the park after sunset";
        String cipher = shift(secret, 7);
        System.out.println("cipher: " + cipher);
        System.out.println("cracked: " + crack(cipher).get(0).plainText()
                + " (shift " + crack(cipher).get(0).shift() + ")");
    }
}
