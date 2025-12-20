package tests;

import base.BaseMobileTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.mobile.MobileArticlePage;
import pages.mobile.MobileMainPage;

public class WikipediaMobileTests extends BaseMobileTest {

    @Test
    void test1_searchAndOpenArticle() {
        // Тест 1: Поиск и открытие статьи
        MobileMainPage mainPage = new MobileMainPage(driver);

        // Открываем поиск
        mainPage.clickSearchField();

        // Ищем статью
        mainPage.searchFor("Java");

        // Открываем первую статью из результатов
        mainPage.clickFirstSearchResult();

        // Проверяем, что статья открылась
         MobileArticlePage articlePage = new MobileArticlePage(driver);
        Assertions.assertTrue(
                articlePage.isArticleOpened(),
                "Статья должна быть открыта"
        );
    }

    @Test
    void test2_checkArticleTitle() {
        // Тест 2: Проверка заголовка статьи
        MobileMainPage mainPage = new MobileMainPage(driver);
        mainPage.clickSearchField();
        mainPage.searchFor("Android");
        mainPage.clickFirstSearchResult();

        MobileArticlePage articlePage = new MobileArticlePage(driver);
        String title = articlePage.getArticleTitle();

        // Проверяем что заголовок содержит искомое слово
        Assertions.assertTrue(
                title.toLowerCase().contains("android"),
                "Заголовок должен содержать 'Android'. Фактический: " + title
        );
    }

    @Test
    void test3_saveArticle() {
        // Тест 3: Сохранение статьи
        MobileMainPage mainPage = new MobileMainPage(driver);
        mainPage.clickSearchField();
        mainPage.searchFor("Selenium");
        mainPage.clickFirstSearchResult();

        MobileArticlePage articlePage = new MobileArticlePage(driver);
        articlePage.saveArticle();

        // Проверяем что статья сохранена
        Assertions.assertTrue(
                articlePage.isArticleSaved(),
                "Статья должна быть помечена как сохраненная"
        );
    }

    @Test
    void test4_navigationBetweenTabs() {
        // Тест 4: Навигация по вкладкам
        MobileMainPage mainPage = new MobileMainPage(driver);

        // Проверяем что на главной есть поле поиска
        Assertions.assertTrue(
                mainPage.isSearchFieldDisplayed(),
                "На главной должно отображаться поле поиска"
        );

        // Переходим на вкладку Explore
        mainPage.goToExploreTab();

        // Возвращаемся на главную (через Saved)
        mainPage.goToSavedTab();
        mainPage.goToExploreTab();
    }

    @Test
    void test5_backNavigation() {
        // Тест 5: Возврат назад
        MobileMainPage mainPage = new MobileMainPage(driver);
        mainPage.clickSearchField();
        mainPage.searchFor("Python");
        mainPage.clickFirstSearchResult();

        MobileArticlePage articlePage = new MobileArticlePage(driver);

        // Проверяем что статья открылась
        Assertions.assertTrue(
                articlePage.isArticleOpened(),
                "Статья Python должна быть открыта"
        );

        // Возвращаемся назад
        articlePage.goBack();

        // Проверяем что вернулись на страницу поиска
        Assertions.assertTrue(
                mainPage.isSearchFieldDisplayed() || driver.getPageSource().contains("search"),
                "Должны вернуться на страницу поиска"
        );
    }
}