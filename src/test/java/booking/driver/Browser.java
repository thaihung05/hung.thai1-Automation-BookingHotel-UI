package booking.driver;

import booking.support.Config;
import com.thoughtworks.gauge.AfterScenario;
import com.thoughtworks.gauge.BeforeScenario;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Browser {

    private static WebDriver driver;

    @BeforeScenario
    public void open() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1400,1000");
        if (Config.headless()) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Config.timeout().multipliedBy(4));
    }

    @AfterScenario
    public void close() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public static WebDriver driver() {
        if (driver == null) {
            throw new IllegalStateException("Chrome chưa được mở");
        }
        return driver;
    }

    static boolean isOpen() {
        return driver != null;
    }
}
