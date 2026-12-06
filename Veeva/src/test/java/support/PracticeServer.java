package support;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.UUID;

/** Serves only bundled practice pages, on an ephemeral loopback port. */
public final class PracticeServer implements AutoCloseable {
    private final HttpServer server;
    private final String authPassword = UUID.randomUUID().toString();
    public PracticeServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String requestedPath = exchange.getRequestURI().getPath();
            byte[] response;
            int status = 200;
            if (requestedPath.equals("/basic-auth")) {
                String expected = "Basic " + Base64.getEncoder().encodeToString(
                        ("Manoj:" + authPassword).getBytes(StandardCharsets.UTF_8));
                if (!expected.equals(exchange.getRequestHeaders().getFirst("Authorization"))) {
                    exchange.getResponseHeaders().set("WWW-Authenticate", "Basic realm=\"Practice\"");
                    status = 401;
                    response = "Authentication required".getBytes(StandardCharsets.UTF_8);
                } else {
                    response = "<h1>Authenticated as Manoj</h1>".getBytes(StandardCharsets.UTF_8);
                }
            } else if (!requestedPath.matches("/[a-z-]+\\.html")) {
                status = 404;
                response = "Not found".getBytes(StandardCharsets.UTF_8);
            } else {
                try (var resource = getClass().getResourceAsStream("/pages" + requestedPath)) {
                    if (resource == null) {
                        status = 404;
                        response = "Not found".getBytes(StandardCharsets.UTF_8);
                    } else {
                        response = resource.readAllBytes();
                    }
                }
            }
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(status, response.length);
            try (var output = exchange.getResponseBody()) { output.write(response); }
        });
        server.start();
    }
    public String url(String page) {
        return "http://127.0.0.1:" + server.getAddress().getPort() + page;
    }
    public String authPassword() { return authPassword; }
    @Override public void close() { server.stop(0); }
}
