import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Optional;

/**
 * Tiny HTTP front-end (JDK built-in server, no dependencies).
 *   POST /shorten   body: https://example.com  (+ header X-TTL-Seconds optional)
 *   GET  /{code}    -> 302 redirect to the long URL (404 if unknown/expired)
 * Usage: java ServerMain [port=8080]
 */
public class ServerMain {
    public static void main(String[] args) throws Exception {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 8080;
        UrlShortener shortener = new UrlShortener();
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/shorten", ex -> {
            if (!"POST".equals(ex.getRequestMethod())) { send(ex, 405, "POST only"); return; }
            String url = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8).strip();
            String ttlHeader = ex.getRequestHeaders().getFirst("X-TTL-Seconds");
            try {
                String code = ttlHeader == null
                        ? shortener.shorten(url)
                        : shortener.shorten(url, Duration.ofSeconds(Long.parseLong(ttlHeader)));
                send(ex, 200, code + "\n");
            } catch (IllegalArgumentException e) {
                send(ex, 400, e.getMessage() + "\n");
            }
        });

        server.createContext("/", ex -> {
            String code = ex.getRequestURI().getPath().substring(1);
            Optional<String> target = code.contains("/") ? Optional.empty() : shortener.resolve(code);
            if (target.isEmpty()) { send(ex, 404, "unknown or expired code\n"); return; }
            ex.getResponseHeaders().set("Location", target.get());
            ex.sendResponseHeaders(302, -1);
            ex.close();
        });

        server.setExecutor(java.util.concurrent.Executors.newCachedThreadPool());
        server.start();
        System.out.println("urlshortener listening on http://localhost:"
                + server.getAddress().getPort() + " (POST /shorten, GET /{code})");
    }

    private static void send(com.sun.net.httpserver.HttpExchange ex, int status, String body) {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        try {
            ex.sendResponseHeaders(status, bytes.length);
            try (OutputStream os = ex.getResponseBody()) { os.write(bytes); }
        } catch (java.io.IOException e) {
            System.err.println("send failed: " + e.getMessage());
        }
    }
}
