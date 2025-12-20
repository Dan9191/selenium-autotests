package utils;

import org.openqa.selenium.By;

public class MobileLocators {

    public static By getSearchContainer(String platform) {
        if ("iOS".equals(platform)) {
            return By.xpath("//XCUIElementTypeButton[@name='Search Wikipedia']");
        } else {
            return By.id("search_container");
        }
    }

    public static By getSearchInput(String platform) {
        if ("iOS".equals(platform)) {
            return By.xpath("//XCUIElementTypeSearchField[@name='Search Wikipedia']");
        } else {
            return By.id("search_src_text");
        }
    }

    public static By getArticleTitle(String platform) {
        if ("iOS".equals(platform)) {
            return By.xpath("//XCUIElementTypeStaticText[@name='firstHeading']");
        } else {
            return By.id("view_page_title_text");
        }
    }
}