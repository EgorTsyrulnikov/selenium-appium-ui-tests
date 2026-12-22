package tests;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.edge.*;
import org.testng.annotations.*;
import pages.WebForm;
import static org.testng.Assert.*;

public class WebTest {
    private EdgeDriver driver;
    private WebForm form;

    @BeforeClass
    public void start() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--window-size=1600,1400");
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        if (!Boolean.getBoolean("visible")) options.addArguments("--headless=new");
        driver = new EdgeDriver(options);
    }

    @BeforeMethod
    public void open() {
        form = new WebForm(driver);
    }

    @DataProvider
    public Object[][] options() {
        return new Object[][] {{"1", "One"}, {"3", "Three"}};
    }

    @Test(dataProvider = "options")
    public void selectOption(String value, String label) {
        assertEquals(form.select(value), label);
    }

    @Test
    public void independentCheckboxes() {
        assertTrue(form.checked(1));
        assertFalse(form.checked(2));
        form.toggleCheck(2);
        form.toggleCheck(1);
        assertFalse(form.checked(1));
        assertTrue(form.checked(2));
    }

    @Test
    public void exclusiveRadioButtons() {
        assertTrue(form.selected(1));
        form.chooseRadio(2);
        assertFalse(form.selected(1));
        assertTrue(form.selected(2));
    }

    @Test
    public void navigateToIndex() {
        assertEquals(form.returnToIndex(), "Index of Available Pages");
    }

    @Test
    public void submitForm() {
        assertEquals(form.submit("Selenium42"), "Received!");
        assertTrue(driver.getCurrentUrl().contains("my-text=Selenium42"));
    }

    @AfterClass(alwaysRun = true)
    public void stop() {
        if (driver != null) driver.quit();
    }
}
