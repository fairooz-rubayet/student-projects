public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        TextSearch ts = new TextSearch();
        ts.addDocument("doc1", "the quick brown fox jumps over the lazy dog");
        ts.addDocument("doc2", "the dog barked at the fox");
        ts.addDocument("doc3", "quick quick hare");

        check(ts.documentCount() == 3, "document count");
        check(ts.termFrequency("doc1", "the") == 2, "term frequency");
        check(ts.search("quick", 10).equals(java.util.List.of("doc3", "doc1")),
              "term frequency ranks doc3 (2x) above doc1 (1x): " + ts.search("quick", 10));
        check(ts.search("fox dog", 10).equals(java.util.List.of("doc1", "doc2")),
              "multi-term ranking by summed tf: " + ts.search("fox dog", 10));
        check(ts.search("nonexistent", 10).isEmpty(), "no-match search empty");
        check(ts.search("the", 1).size() == 1, "limit respected");

        ts.addDocument("doc1", "completely different content");
        check(ts.termFrequency("doc1", "fox") == 0, "re-adding an id replaces old terms");
        ts.removeDocument("doc2");
        check(ts.search("barked", 10).isEmpty(), "removed document no longer searchable");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
