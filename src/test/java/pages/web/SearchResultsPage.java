package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchResultsPage {

    private final WebDriver driver;

    private final By searchResults = By.cssSelector(".mw-search-result");
    private final By resultHeadings = By.cssSelector(".mw-search-result-heading a");
    private final By searchStats = By.cssSelector(".results-info");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getNumberOfResults() {
        return driver.findElements(searchResults).size();
    }

    public List<WebElement> getAllResultLinks() {
        return driver.findElements(resultHeadings);
    }

    public void clickOnResult(int index) {
        driver.findElements(resultHeadings).get(index).click();
    }

    public boolean containsResult(String expectedText) {
        return driver.getPageSource().toLowerCase().contains(expectedText.toLowerCase());
    }

    public String getSearchStats() {
        return driver.findElement(searchStats).getText();
    }
}
