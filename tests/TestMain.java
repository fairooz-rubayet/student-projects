import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Optional;

public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    public static void main(String[] args) {
        Instant t0 = Instant.parse("2026-01-01T00:00:00Z");
        UrlShortener s = new UrlShortener(Clock.fixed(t0, ZoneOffset.UTC));

        String c1 = s.shorten("https://example.com/a");
        String c2 = s.shorten("https://example.com/b");
        check(!c1.equals(c2), "codes are unique");
        check(s.resolve(c1).orElse("").equals("https://example.com/a"), "resolve roundtrip");
        check(s.resolve("nope").isEmpty(), "unknown code resolves empty");
        check(s.clicks(c1) == 1, "click counted");
        check(s.clicks("nope") == -1, "unknown code clicks = -1");

        String expiring = s.shorten("https://example.com/temp", Duration.ofMinutes(5));
        UrlShortener later = new UrlShortener(Clock.fixed(t0.plusSeconds(301), ZoneOffset.UTC));
        // expiry uses the shortener's own clock at resolve time; recreate with later clock sharing nothing:
        // instead verify with same-instance clock semantics via a fresh shortener whose clock jumps:
        MutableClock mc = new MutableClock(t0);
        UrlShortener sm = new UrlShortener(mc);
        String code = sm.shorten("https://example.com/temp", Duration.ofMinutes(5));
        check(sm.resolve(code).isPresent(), "not expired yet");
        mc.advance(Duration.ofMinutes(6));
        check(sm.resolve(code).isEmpty(), "expired link no longer resolves");
        check(later.size() == 0, "fresh instance starts empty (sanity)");

        boolean threw = false;
        try { s.shorten("ftp://example.com"); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "non-http url rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }

    static class MutableClock extends Clock {
        private Instant instant;
        MutableClock(Instant instant) { this.instant = instant; }
        void advance(Duration d) { instant = instant.plus(d); }
        @Override public java.time.ZoneId getZone() { return ZoneOffset.UTC; }
        @Override public Clock withZone(java.time.ZoneId zone) { return this; }
        @Override public Instant instant() { return instant; }
    }
}
