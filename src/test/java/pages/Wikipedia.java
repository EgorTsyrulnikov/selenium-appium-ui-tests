package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class Wikipedia {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public Wikipedia(AndroidDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    private By id(String name) {
        return AppiumBy.id("org.wikipedia:id/" + name);
    }

    private WebElement tapTarget(String name) {
        return wait.until(elementToBeClickable(id(name)));
    }

    public void skipWelcome() {
        tapTarget("fragment_onboarding_skip_button").click();
    }

    public boolean homeVisible() {
        return tapTarget("search_container").isDisplayed();
    }

    public void search(String query) {
        tapTarget("search_container").click();
        tapTarget("search_src_text").sendKeys(query);
    }

    public String result(String title) {
        By match = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"org.wikipedia:id/page_list_item_title\").text(\"" + title + "\")");
        return wait.until(visibilityOfElementLocated(match)).getText();
    }

    public String clearQuery() {
        tapTarget("search_close_btn").click();
        return wait.until(d -> {
            String text = d.findElement(id("search_src_text")).getText();
            return text.isEmpty() || text.equals("Search Wikipedia") ? text : null;
        });
    }
}
