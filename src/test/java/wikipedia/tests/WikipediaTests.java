package wikipedia.tests;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import wikipedia.pages.ArticlePage;
import wikipedia.pages.MainPage;
import wikipedia.pages.SearchPage;
import wikipedia.utils.DriverManager;

public class WikipediaTests {
    private MainPage mainPage;
    private SearchPage searchPage;
    private ArticlePage articlePage;

    @BeforeClass
    public void setup() {
        System.out.println("=== ПОДГОТОВКА К ТЕСТАМ ===");
        System.out.println("1. Убедитесь, что эмулятор запущен");
        System.out.println("2. Убедитесь, что Appium Desktop запущен");
        System.out.println("3. Wikipedia должна быть установлена на эмуляторе");


        mainPage = new MainPage();
        searchPage = new SearchPage();
        articlePage = new ArticlePage();


        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        mainPage.skipOnboarding();
    }

    @Test(priority = 1)
    public void testSearchArticle() {
        System.out.println("\n=== ТЕСТ 1: ПОИСК СТАТЬИ ===");

        try {

            mainPage.clickSearch();
            Thread.sleep(2000);


            mainPage.typeSearch("Appium");
            Thread.sleep(3000);


            searchPage.clickFirstResult();
            Thread.sleep(3000);


            String title = articlePage.getTitle();
            System.out.println("Найден заголовок: " + title);


            if (title.isEmpty()) {
                Assert.fail("Заголовок статьи пустой!");
            }

            Assert.assertTrue(title.contains("Appium") || title.contains("appium"),
                "Заголовок должен содержать 'Appium'. Получено: " + title);

            System.out.println("✓ Тест 1 пройден успешно!");

        } catch (Exception e) {
            System.out.println("✗ Тест 1 упал с ошибкой: " + e.getMessage());
            Assert.fail("Тест упал: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void testArticleContent() {
        System.out.println("\n=== ТЕСТ 2: ПРОВЕРКА СОДЕРЖИМОГО ===");

        try {

            boolean isDisplayed = articlePage.isContentDisplayed();
            System.out.println("Статья отображается: " + isDisplayed);

            Assert.assertTrue(isDisplayed, "Статья должна отображаться");
            System.out.println("✓ Тест 2 пройден успешно!");

        } catch (Exception e) {
            System.out.println("✗ Тест 2 упал с ошибкой: " + e.getMessage());
            Assert.fail("Тест упал: " + e.getMessage());
        }
    }

    @AfterClass
    public void tearDown() {
        System.out.println("\n=== ЗАВЕРШЕНИЕ ТЕСТОВ ===");
        DriverManager.quitDriver();
    }
}