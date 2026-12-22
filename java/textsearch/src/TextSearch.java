import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Tiny inverted-index search: documents are scored by summed term
 * frequency over the query terms; ties break by document id.
 */
public class TextSearch {

    private final Map<String, Map<String, Integer>> docTerms = new HashMap<>();
    private final Map<String, Map<String, Integer>> index = new HashMap<>();

    public void addDocument(String id, String text) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("document id required");
        removeDocument(id); // replace semantics if id already present
        Map<String, Integer> freq = new HashMap<>();
        for (String tok : tokenize(text)) freq.merge(tok, 1, Integer::sum);
        docTerms.put(id, freq);
        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            index.computeIfAbsent(e.getKey(), k -> new HashMap<>()).put(id, e.getValue());
        }
    }

    public void removeDocument(String id) {
        Map<String, Integer> freq = docTerms.remove(id);
        if (freq == null) return;
        for (String term : freq.keySet()) {
            Map<String, Integer> postings = index.get(term);
            if (postings != null) {
                postings.remove(id);
                if (postings.isEmpty()) index.remove(term);
            }
        }
    }

    public List<String> search(String query, int limit) {
        if (limit <= 0) throw new IllegalArgumentException("limit must be positive");
        Map<String, Integer> scores = new HashMap<>();
        for (String term : tokenize(query)) {
            Map<String, Integer> postings = index.getOrDefault(term, Map.of());
            for (Map.Entry<String, Integer> e : postings.entrySet()) {
                scores.merge(e.getKey(), e.getValue(), Integer::sum);
            }
        }
        List<Map.Entry<String, Integer>> ranked = new ArrayList<>(scores.entrySet());
        ranked.sort(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                .thenComparing(Map.Entry.comparingByKey()));
        List<String> out = new ArrayList<>();
        for (int i = 0; i < Math.min(limit, ranked.size()); i++) out.add(ranked.get(i).getKey());
        return out;
    }

    public int termFrequency(String docId, String term) {
        return docTerms.getOrDefault(docId, Map.of()).getOrDefault(term.toLowerCase(), 0);
    }

    public int documentCount() { return docTerms.size(); }

    static List<String> tokenize(String text) {
        List<String> out = new ArrayList<>();
        if (text == null) return out;
        for (String t : text.toLowerCase().split("[^a-z0-9]+")) if (!t.isBlank()) out.add(t);
        return out;
    }

    public static void main(String[] args) {
        TextSearch ts = new TextSearch();
        ts.addDocument("doc1", "the quick brown fox jumps over the lazy dog");
        ts.addDocument("doc2", "the dog barked at the fox");
        ts.addDocument("doc3", "quick quick hare");
        System.out.println("search 'quick fox': " + ts.search("quick fox", 10));
        System.out.println("search 'the': " + ts.search("the", 10));
    }
}
