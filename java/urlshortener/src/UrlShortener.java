import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory URL shortener core: base-62 codes, optional TTL expiry
 * (Clock-injectable for tests), and per-code click counting.
 */
public class UrlShortener {

    private static final char[] ALPHABET =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    private static class Entry {
        final String url;
        final Instant expiresAt; // null = never
        final AtomicLong clicks = new AtomicLong();
        Entry(String url, Instant expiresAt) { this.url = url; this.expiresAt = expiresAt; }
    }

    private final ConcurrentHashMap<String, Entry> byCode = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(0);
    private final Clock clock;

    public UrlShortener(Clock clock) {
        if (clock == null) throw new IllegalArgumentException("clock required");
        this.clock = clock;
    }

    public UrlShortener() { this(Clock.systemUTC()); }

    public String shorten(String url) { return shorten(url, null); }

    public String shorten(String url, Duration ttl) {
        if (url == null || !(url.startsWith("http://") || url.startsWith("https://"))) {
            throw new IllegalArgumentException("url must start with http:// or https://");
        }
        Instant expires = ttl == null ? null : clock.instant().plus(ttl);
        String code = base62(counter.incrementAndGet());
        byCode.put(code, new Entry(url, expires));
        return code;
    }

    public Optional<String> resolve(String code) {
        if (code == null) return Optional.empty();
        Entry e = byCode.get(code);
        if (e == null) return Optional.empty();
        if (e.expiresAt != null && !clock.instant().isBefore(e.expiresAt)) {
            byCode.remove(code, e);
            return Optional.empty();
        }
        e.clicks.incrementAndGet();
        return Optional.of(e.url);
    }

    /** @return click count, or -1 for an unknown code */
    public long clicks(String code) {
        Entry e = code == null ? null : byCode.get(code);
        return e == null ? -1 : e.clicks.get();
    }

    public int size() { return byCode.size(); }

    static String base62(long value) {
        if (value == 0) return "0";
        StringBuilder sb = new StringBuilder();
        long v = value;
        while (v > 0) {
            sb.append(ALPHABET[(int) (v % 62)]);
            v /= 62;
        }
        return sb.reverse().toString();
    }
}
