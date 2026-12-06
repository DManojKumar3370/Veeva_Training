package support;

import java.net.URI;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

/** Selenium Manager locates/downloads a driver; no machine-specific driver paths. */
public final class BrowserFactory {
    private BrowserFactory() { }
    public static WebDriver create(String browser) {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chrome = new ChromeOptions();
                if (headless) chrome.addArguments("--headless=new");
                chrome.addArguments("--window-size=1280,1000");
                return remoteUrl(browser) == null ? new ChromeDriver(chrome) : remote(browser, chrome);
            case "edge":
                EdgeOptions edge = new EdgeOptions();
                if (headless) edge.addArguments("--headless=new");
                edge.addArguments("--window-size=1280,1000");
                return remoteUrl(browser) == null ? new EdgeDriver(edge) : remote(browser, edge);
            case "firefox":
                FirefoxOptions firefox = new FirefoxOptions();
                if (headless) firefox.addArguments("-headless");
                return remoteUrl(browser) == null ? new FirefoxDriver(firefox) : remote(browser, firefox);
            default:
                throw new IllegalArgumentException("Choose chrome, edge, or firefox");
        }
    }
    private static String remoteUrl(String browser) {
        return System.getProperty("webdriver." + browser.toLowerCase() + ".remoteUrl");
    }
    private static WebDriver remote(String browser, Capabilities options) {
        try {
            return new RemoteWebDriver(URI.create(remoteUrl(browser)).toURL(), options);
        } catch (java.net.MalformedURLException exception) {
            throw new IllegalArgumentException("Invalid WebDriver server URL", exception);
        }
    }
}
