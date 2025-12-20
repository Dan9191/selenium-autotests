package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MobileMainPage {

    private final AndroidDriver driver;

    // Локаторы для элементов Wikipedia Android app
    private final By searchContainer = By.id("search_container");
    private final By searchInput = By.id("search_src_text");
    private final By searchResults = By.id("page_list_item_title");
    private final By exploreTab = By.xpath("//android.widget.FrameLayout[@content-desc='Explore']");
    private final By savedTab = By.xpath("//android.widget.FrameLayout[@content-desc='Saved']");

    public MobileMainPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void clickSearchField() {
        driver.findElement(searchContainer).click();
    }

    public void searchFor(String text) {
        WebElement searchField = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        searchField.sendKeys(text);
    }

    public void clickFirstSearchResult() {
        driver.findElements(searchResults).get(0).click();
    }

    public void goToExploreTab() {
        driver.findElement(exploreTab).click();
    }

    public void goToSavedTab() {
        driver.findElement(savedTab).click();
    }

    public boolean isSearchFieldDisplayed() {
        try {
            return driver.findElement(searchContainer).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
