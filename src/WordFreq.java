import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Text statistics: word frequencies, averages, and Flesch reading ease. */
public class WordFreq {

    public record Analysis(int totalWords, int uniqueWords, double avgWordLength,
                           double fleschReadingEase, List<Map.Entry<String, Integer>> top) {}

    public static Analysis analyze(String text, int topN) {
        Map<String, Integer> freq = new HashMap<>();
        long charTotal = 0;
        if (text != null) {
            for (String w : text.toLowerCase().split("[^a-z0-9']+")) {
                if (w.isBlank()) continue;
                freq.merge(w, 1, Integer::sum);
                charTotal += w.length();
            }
        }
        int total = freq.values().stream().mapToInt(Integer::intValue).sum();
        if (total == 0) return new Analysis(0, 0, 0.0, 0.0, List.of());

        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(freq.entrySet());
        sorted.sort(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                .thenComparing(Map.Entry.comparingByKey()));

        int sentences = Math.max(1, text.split("[.!?]+").length);
        long syllables = 0;
        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            syllables += (long) countSyllables(e.getKey()) * e.getValue();
        }
        double flesch = 206.835 - 1.015 * ((double) total / sentences)
                - 84.6 * ((double) syllables / total);
        flesch = Math.max(0.0, Math.min(100.0, flesch));
        return new Analysis(total, freq.size(), (double) charTotal / total, flesch,
                List.copyOf(sorted.subList(0, Math.min(topN, sorted.size()))));
    }

    /** Vowel-group heuristic: count vowel groups, drop a trailing silent 'e'. */
    static int countSyllables(String word) {
        int groups = 0;
        boolean prevVowel = false;
        for (char c : word.toCharArray()) {
            boolean vowel = "aeiouy".indexOf(c) >= 0;
            if (vowel && !prevVowel) groups++;
            prevVowel = vowel;
        }
        if (word.endsWith("e") && groups > 1) groups--;
        return Math.max(1, groups);
    }
}
