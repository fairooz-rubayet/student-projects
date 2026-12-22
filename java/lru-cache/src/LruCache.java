import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Fixed-capacity LRU cache. Backed by an access-ordered LinkedHashMap:
 * get/put refresh recency, and inserting beyond capacity evicts the
 * least-recently-used entry. Not thread-safe (single-threaded use).
 */
public class LruCache<K, V> extends LinkedHashMap<K, V> {

    private final int capacity;

    public LruCache(int capacity) {
        super(16, 0.75f, true);
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be positive");
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }

    public int capacity() { return capacity; }

    public static void main(String[] args) {
        LruCache<String, Integer> cache = new LruCache<>(2);
        cache.put("a", 1);
        cache.put("b", 2);
        System.out.println("get a -> " + cache.get("a") + "  (a is now most-recent)");
        cache.put("c", 3); // evicts b
        System.out.println("cache after eviction: " + cache);
    }
}
