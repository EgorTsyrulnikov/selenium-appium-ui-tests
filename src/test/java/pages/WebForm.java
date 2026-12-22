package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class WebForm {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public WebForm(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        driver.get(System.getProperty("form.url", "https://www.selenium.dev/selenium/web/web-form.html"));
        wait.until(visibilityOfElementLocated(By.id("my-text-id")));
    }

    private WebElement control(String id) {
        return wait.until(elementToBeClickable(By.id("my-" + id)));
    }

    public String select(String value) {
        Select options = new Select(driver.findElement(By.name("my-select")));
        options.selectByValue(value);
        return options.getFirstSelectedOption().getText();
    }

    public void toggleCheck(int index) {
        control("check-" + index).click();
    }

    public boolean checked(int index) {
        return control("check-" + index).isSelected();
    }

    public void chooseRadio(int index) {
        control("radio-" + index).click();
    }

    public boolean selected(int index) {
        return control("radio-" + index).isSelected();
    }

    public String returnToIndex() {
        wait.until(elementToBeClickable(By.cssSelector("a[href='./index.html']"))).click();
        wait.until(urlContains("/web/index.html"));
        return driver.getTitle();
    }

    public String submit(String text) {
        control("text-id").sendKeys(text);
        wait.until(elementToBeClickable(By.cssSelector("button"))).click();
        return wait.until(visibilityOfElementLocated(By.id("message"))).getText();
    }
}
