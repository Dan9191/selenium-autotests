package tests;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.web.ArticlePage;
import pages.web.MainPage;

import java.time.Duration;
import java.util.List;

public class WikipediaWebTests extends BaseTest {

    @Test
    void openMainPageTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        Assertions.assertTrue(
                mainPage.isLogoDisplayed(),
                "Логотип Wikipedia должен отображаться"
        );

        // Добавим проверку языка страницы
        String htmlLang = driver.findElement(By.tagName("html")).getAttribute("lang");
        Assertions.assertEquals("en", htmlLang, "Язык страницы должен быть английским");
    }

    @Test
    void searchArticleTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.search("Selenium");

        ArticlePage articlePage = new ArticlePage(driver);
        String headingText = articlePage.getHeadingText();

        Assertions.assertTrue(
                headingText.contains("Selenium"),
                "Заголовок статьи должен содержать Selenium. Получено: " + headingText
        );

        // Проверим наличие информационного бокса у статьи
        boolean hasInfoBox = !driver.findElements(By.cssSelector(".infobox")).isEmpty();
        Assertions.assertTrue(hasInfoBox, "Статья должна содержать информационный бокс");
    }

    @ParameterizedTest
    @ValueSource(strings = {"Java", "Python", "JavaScript", "C++", "Kotlin"})
    void searchMultipleProgrammingLanguagesTest(String language) {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.search(language);

        ArticlePage articlePage = new ArticlePage(driver);
        String headingText = articlePage.getHeadingText();

        Assertions.assertTrue(
                headingText.toLowerCase().contains(language.toLowerCase()),
                "Заголовок должен содержать " + language + ". Получено: " + headingText
        );

        // Проверим, что статья содержит содержание
        boolean hasTableOfContents = !driver.findElements(By.id("toc")).isEmpty();
        Assertions.assertTrue(hasTableOfContents,
                "Статья о " + language + " должна содержать оглавление");
    }

    @ParameterizedTest
    @CsvSource({
            "Tesla, Tesla",
            "Einstein, Эйнштейн (значения)",
            "Curie, Кюри",
            "Darwin, Darwin"
    })
    void searchScientistsAndVerifyFullNameTest(String searchTerm, String expectedName) {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.search(searchTerm);

        ArticlePage articlePage = new ArticlePage(driver);
        String headingText = articlePage.getHeadingText();

        Assertions.assertEquals(expectedName, headingText,
                "Заголовок статьи должен быть " + expectedName + ". Получено: " + headingText);
    }

    @Test
    void searchNonExistentArticleTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        String nonExistentQuery = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя" +
                System.currentTimeMillis();

        mainPage.search(nonExistentQuery);

        // Основная проверка: система должна обработать запрос без ошибок
        String currentUrl = driver.getCurrentUrl();
        String pageTitle = driver.getTitle();

        // Проверяем, что:
        // 1. Мы не остались на главной странице
        Assertions.assertNotEquals("https://www.wikipedia.org/", currentUrl, "Поиск должен перенаправлять на другую страницу");

        // 2. Страница загрузилась без критических ошибок
        Assertions.assertFalse(
                pageTitle.toLowerCase().contains("error") ||
                        pageTitle.toLowerCase().contains("not found") &&
                                !pageTitle.toLowerCase().contains("search results"),
                "Страница не должна содержать ошибок в заголовке"
        );

        // 3. Есть какой-то контент
        String bodyText = driver.findElement(By.tagName("body")).getText();
        Assertions.assertTrue(
                bodyText.length() > 100,
                "Страница должна содержать контент"
        );

        System.out.println("Поиск несуществующей статьи выполнен. " +
                "URL: " + currentUrl + ", Заголовок: " + pageTitle);
    }

    @Test
    void verifyMainPageElementsTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        // Используем явное ожидание для загрузки элементов
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // Проверим основные элементы
        Assertions.assertAll(
                () -> {
                    WebElement searchInput = wait.until(ExpectedConditions
                            .visibilityOfElementLocated(By.id("searchInput")));
                    Assertions.assertTrue(searchInput.isDisplayed(), "Поле поиска должно отображаться");
                },
                () -> {
                    WebElement logo = wait.until(ExpectedConditions
                            .visibilityOfElementLocated(By.className("central-featured-logo")));
                    Assertions.assertTrue(logo.isDisplayed(), "Логотип должен отображаться");
                },
                () -> {
                    List<WebElement> languageElements = wait.until(ExpectedConditions
                            .presenceOfAllElementsLocatedBy(By.cssSelector(".central-featured a")));
                    Assertions.assertTrue(languageElements.size() > 5,
                            "Должно быть несколько языковых ссылок. Найдено: " + languageElements.size());
                }
        );

        // Дополнительная проверка: убедимся, что страница полностью загружена
        wait.until(d -> ((JavascriptExecutor) d)
                .executeScript("return document.readyState").equals("complete"));
    }

    @Test
    void searchWithSpecialCharactersTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        // Тестируем поиск со специальными символами
        String[] testQueries = {"C#", "C++", "R&D", "AT&T", "M&M's"};

        for (String query : testQueries) {
            driver.navigate().to("https://www.wikipedia.org/");

            // Логируем перед поиском
            System.out.println("Выполняем поиск: " + query);

            mainPage.search(query);

            // Ждем загрузки страницы
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

            try {
                // Проверяем, что страница загрузилась
                wait.until(d -> ((JavascriptExecutor) d)
                        .executeScript("return document.readyState").equals("complete"));

                // Проверяем, что заголовок не содержит ошибок
                String title = driver.getTitle();
                Assertions.assertFalse(
                        title.toLowerCase().contains("error") ||
                                title.toLowerCase().contains("not found") ||
                                title.toLowerCase().contains("invalid search"),
                        "Заголовок страницы содержит ошибку для запроса '" + query + "': " + title
                );

                // Проверяем, что URL изменился (не остались на главной)
                String url = driver.getCurrentUrl();
                Assertions.assertNotEquals("https://www.wikipedia.org/", url, "Поиск должен перенаправлять на другую страницу. URL: " + url);

                // Проверяем наличие какого-либо контента
                String bodyText = driver.findElement(By.tagName("body")).getText();
                Assertions.assertTrue(
                        bodyText.length() > 50,
                        "Страница должна содержать контент для запроса '" + query + "'"
                );

                System.out.println("✓ Поиск '" + query + "' успешен. Заголовок: " + title);

            } catch (TimeoutException e) {
                Assertions.fail("Таймаут при загрузке страницы для запроса '" + query + "'");
            } catch (Exception e) {
                Assertions.fail("Ошибка при поиске '" + query + "': " + e.getMessage());
            }

            // Короткая пауза между тестами
            try { Thread.sleep(1000); } catch (InterruptedException e) { /* игнорируем */ }
        }
    }
}
