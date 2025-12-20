package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MobileArticlePage {

    private final AndroidDriver driver;

    // Локаторы
    private final By articleTitle = By.id("view_page_title_text");
    private final By saveButton = By.id("article_menu_bookmark");
    private final By savedNotification = By.id("snackbar_text");
    private final By backButton = By.xpath("//android.widget.ImageButton[@content-desc='Navigate up']");

    public MobileArticlePage(AndroidDriver driver) {
        this.driver = driver;
    }

    public String getArticleTitle() {
        WebElement title = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(articleTitle));
        return title.getText();
    }

    public void saveArticle() {
        driver.findElement(saveButton).click();
    }

    public boolean isArticleSaved() {
        try {
            WebElement notification = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(savedNotification));
            return notification.getText().toLowerCase().contains("saved");
        } catch (Exception e) {
            return false;
        }
    }

    public void goBack() {
        driver.findElement(backButton).click();
    }

    public boolean isArticleOpened() {
        try {
            return driver.findElement(articleTitle).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}