package wikipedia.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import wikipedia.utils.DriverManager;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class SearchPage {
    private AndroidDriver driver;

    public SearchPage() {
        this.driver = DriverManager.getDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    }

    private By results = AppiumBy.id("org.wikipedia:id/page_list_item_title");

    public void clickFirstResult() {
        try {
            List<WebElement> allResults = driver.findElements(results);
            if (!allResults.isEmpty()) {
                allResults.get(0).click();
                System.out.println("Открыли первую статью");
            } else {
                System.out.println("Нет результатов поиска");
            }
        } catch (Exception e) {
            System.out.println("Не могу открыть статью: " + e.getMessage());
        }
    }

    public String getFirstResultText() {
        try {
            List<WebElement> allResults = driver.findElements(results);
            if (!allResults.isEmpty()) {
                return allResults.get(0).getText();
            }
        } catch (Exception e) {
            System.out.println("Не могу прочитать результат: " + e.getMessage());
        }
        return "";
    }
}