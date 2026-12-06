package checkboxes_alerts;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BasicAuthenticationTest extends BrowserTest {
    @Test void authenticatesWithTemporaryCredentials() throws Exception {
        String endpoint = server.url("/basic-auth");
        HttpResponse<String> unauthenticated = HttpClient.newHttpClient().send(
                HttpRequest.newBuilder(URI.create(endpoint)).GET().build(),
                HttpResponse.BodyHandlers.ofString());
        assertEquals(401, unauthenticated.statusCode());
        // This URL technique is a training example on loopback only.
        // The generated password lasts for this test and is never printed.
        URI address = URI.create(endpoint);
        URI authenticated = new URI("http", "Manoj:" + server.authPassword(),
                address.getHost(), address.getPort(), "/basic-auth", null, null);
        driver.get(authenticated.toString());
        assertEquals("Authenticated as Manoj", driver.findElement(By.tagName("h1")).getText());
    }
}
