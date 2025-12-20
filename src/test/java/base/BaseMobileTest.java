package base;

import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.FileInputStream;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class BaseMobileTest {

    protected AndroidDriver driver;

    @BeforeEach
    public void setUp() throws Exception {
        // Читаем настройки из properties файла
        Properties props = new Properties();
        props.load(new FileInputStream("src/test/resources/appium.properties"));

        // Настраиваем capabilities
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", props.getProperty("platform.name"));
        caps.setCapability("deviceName", props.getProperty("device.name"));
        caps.setCapability("platformVersion", props.getProperty("platform.version"));
        caps.setCapability("appPackage", props.getProperty("app.package"));
        caps.setCapability("appActivity", props.getProperty("app.activity"));
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("noReset", true); // Не сбрасывать данные приложения

        // Создаем драйвер
        String appiumUrl = props.getProperty("appium.url");
        driver = new AndroidDriver(new URL(appiumUrl), caps);

        // Неявное ожидание
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
