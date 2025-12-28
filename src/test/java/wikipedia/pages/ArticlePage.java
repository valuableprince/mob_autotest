package wikipedia.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import wikipedia.utils.DriverManager;

import java.util.concurrent.TimeUnit;

public class ArticlePage {
    private AndroidDriver driver;

    public ArticlePage() {
        this.driver = DriverManager.getDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    }

    private By articleTitle = AppiumBy.id("org.wikipedia:id/view_page_title_text");
    private By content = By.className("android.webkit.WebView");

    public String getTitle() {
        try {
            WebElement titleElement = driver.findElement(articleTitle);
            return titleElement.getText();
        } catch (Exception e) {
            System.out.println("Не могу найти заголовок: " + e.getMessage());
            return "";
        }
    }

    public boolean isContentDisplayed() {
        try {
            WebElement contentElement = driver.findElement(content);
            return contentElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}