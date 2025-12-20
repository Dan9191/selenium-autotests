package tests;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.web.ArticlePage;
import pages.web.MainPage;

import java.util.Objects;

public class WikipediaWebTests extends BaseTest {

    @Test
    void openMainPageTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        Assertions.assertTrue(
                mainPage.isLogoDisplayed(),
                "Логотип Wikipedia должен отображаться"
        );
    }

    @Test
    void searchArticleTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.search("Selenium");

        ArticlePage articlePage = new ArticlePage(driver);

        Assertions.assertTrue(
                articlePage.getHeadingText().contains("Selenium"),
                "Заголовок статьи должен содержать Selenium"
        );
    }

//    @Test
//    void correctUrlAfterSearchTest() {
//        MainPage mainPage = new MainPage(driver);
//        mainPage.open();
//        mainPage.search("Java");
//
//        Assertions.assertTrue(
//                Objects.requireNonNull(driver.getCurrentUrl()).contains("Java"),
//                "URL должен содержать Java" + driver.getCurrentUrl()
//        );
//    }

    @Test
    void pageTitleTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        Assertions.assertEquals(
                "Wikipedia",
                driver.getTitle(),
                "Заголовок страницы должен быть Wikipedia"
        );
    }
}
