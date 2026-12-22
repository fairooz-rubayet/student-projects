public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        WordFreq.Analysis a = WordFreq.analyze("the cat sat on the mat. The cat ran!", 2);
        check(a.totalWords() == 9, "word count");
        check(a.uniqueWords() == 6, "unique words");
        check(a.top().get(0).getKey().equals("the") && a.top().get(0).getValue() == 3, "top word the x3");
        check(a.top().get(1).getKey().equals("cat") && a.top().get(1).getValue() == 2, "second word cat x2");
        check(a.avgWordLength() > 2.0 && a.avgWordLength() < 4.0, "avg word length sane: " + a.avgWordLength());
        check(a.fleschReadingEase() > 50.0, "simple text reads easy: " + a.fleschReadingEase());

        WordFreq.Analysis empty = WordFreq.analyze("", 5);
        check(empty.totalWords() == 0 && empty.top().isEmpty(), "empty text handled");

        check(WordFreq.countSyllables("cat") == 1, "syllables cat=1");
        check(WordFreq.countSyllables("reading") == 2, "syllables reading=2");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
