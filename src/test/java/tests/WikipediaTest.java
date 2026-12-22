package tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.URI;
import org.testng.annotations.*;
import pages.Wikipedia;
import static org.testng.Assert.*;

public class WikipediaTest {
    private AndroidDriver driver;
    private Wikipedia wiki;

    @BeforeMethod
    public void start() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName("egor-tsyrulnikov")
            .setAppPackage("org.wikipedia")
            .setAppActivity("org.wikipedia.main.MainActivity")
            .setAppWaitActivity("org.wikipedia.*")
            .setAutoGrantPermissions(true)
            .setNoReset(false);
        String serial = System.getProperty("udid");
        if (serial != null) options.setUdid(serial);
        String server = System.getProperty("appium.url", "http://127.0.0.1:4723");
        driver = new AndroidDriver(URI.create(server).toURL(), options);
        wiki = new Wikipedia(driver);
        wiki.skipWelcome();
    }

    @Test
    public void onboardingOpensHome() {
        assertTrue(wiki.homeVisible(), "Поиск на главном экране недоступен");
    }

    @Test
    public void clearSearch() {
        wiki.search("Mars");
        assertFalse(wiki.clearQuery().contains("Mars"));
    }

    @Test
    public void findPlanet() {
        wiki.search("Saturn");
        assertEquals(wiki.result("Saturn"), "Saturn");
    }

    @AfterMethod(alwaysRun = true)
    public void stop() {
        if (driver != null) driver.quit();
        driver = null;
    }
}
