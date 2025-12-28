package wikipedia.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import wikipedia.utils.DriverManager;
import java.time.Duration;

public class MainPage {
    private AndroidDriver driver;

    public MainPage() {
        this.driver = DriverManager.getDriver();
    }

    private By searchButton = AppiumBy.id("org.wikipedia:id/search_container");
    private By searchField = AppiumBy.id("org.wikipedia:id/search_src_text");
    private By skipButton = AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button");

    // Методы
    public void skipOnboarding() {
        try {
            driver.findElement(skipButton).click();
        } catch (Exception e) {
        }
    }

    public void clickSearch() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public void typeSearch(String text) {
        WebElement field = driver.findElement(searchField);
        field.clear();
        field.sendKeys(text);
    }
}