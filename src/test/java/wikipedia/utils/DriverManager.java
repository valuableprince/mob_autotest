package wikipedia.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.URL;
import java.time.Duration;

public class DriverManager {
    private static AndroidDriver driver;

    public static AndroidDriver getDriver() {
        if (driver == null) {
            try {
                System.out.println("=== ПОДКЛЮЧЕНИЕ К APPIUM 1.22.3 ===");
                
                String appiumUrl = "http://127.0.0.1:4723/wd/hub";
                System.out.println("URL Appium: " + appiumUrl);

                DesiredCapabilities caps = getDesiredCapabilities();

                System.out.println("Capabilities установлены");

                driver = new AndroidDriver(new URL(appiumUrl), caps);

                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

                System.out.println("✓ Драйвер успешно создан!");
                System.out.println("Текущая активность: " + driver.currentActivity());

                Thread.sleep(8000);

            } catch (Exception e) {
                System.out.println("✗ ОШИБКА создания драйвера: " + e.getMessage());
                System.out.println("Возможные причины:");
                System.out.println("1. Неправильный deviceName");
                System.out.println("2. Appium не запущен");
                System.out.println("3. Wikipedia не установлена");
                e.printStackTrace();
            }
        }
        return driver;
    }

    private static DesiredCapabilities getDesiredCapabilities() {
        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "Pixel_4_API_33");
        caps.setCapability("automationName", "UiAutomator2");

        caps.setCapability("appPackage", "org.wikipedia");
        caps.setCapability("appActivity", "org.wikipedia.main.MainActivity");

        caps.setCapability("noReset", true);
        caps.setCapability("fullReset", false);
        caps.setCapability("unicodeKeyboard", true);
        caps.setCapability("resetKeyboard", true);
        return caps;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
            System.out.println("Драйвер закрыт");
        }
    }
}