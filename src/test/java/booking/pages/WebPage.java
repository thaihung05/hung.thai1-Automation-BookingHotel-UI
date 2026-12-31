package booking.pages;

import booking.support.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class WebPage {

    private static final By ALERT = By.cssSelector(".booking-card .alert-danger");
    private static final By ALERT_ITEMS = By.cssSelector(".booking-card .alert-danger li");
    private static final By CONFIRMED = text("Booking Confirmed");
    private static final By CRASH = By.xpath("//*[contains(text(),'This page couldn')]");
    private static final By PRICE_PER_NIGHT = By.xpath(
            "//span[normalize-space()='per night']/preceding-sibling::span");
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public WebPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Config.timeout());
    }

    public static By button(String label) {
        return By.xpath("//button[normalize-space()=\"" + label + "\"]");
    }

    public static By field(String placeholder) {
        return By.cssSelector("input[placeholder='" + placeholder + "']");
    }

    public static By inputOf(String label) {
        return By.xpath("//label[normalize-space()=\"" + label + "\"]/following-sibling::div//input");
    }

    public static By bookNow(String roomId) {
        return By.cssSelector("#rooms a[href^='/reservation/" + roomId + "?']");
    }

    public static By text(String text) {
        String contains = "contains(., \"" + text + "\")";
        return By.xpath("//body//*[" + contains + " and not(*[" + contains + "])]");
    }

    public void open(String path) {
        driver.get(Config.baseUrl() + path);
    }

    public void waitVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitHidden(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void click(By locator) {
        ready(locator).click();
    }

    public void doubleClick(By locator) {
        new Actions(driver).doubleClick(ready(locator)).perform();
    }

    public void type(By locator, String value) {
        WebElement input = ready(locator);
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        input.sendKeys(value);
    }

    public void typeDate(By locator, LocalDate date) {
        type(locator, date.format(DATE_FORMAT));
        driver.findElement(locator).sendKeys(Keys.ESCAPE);
        wait.until(ExpectedConditions.attributeToBe(locator, "value", date.format(DATE_FORMAT)));
    }

    public void waitForSearchResponse() {
        wait.until(d -> ((JavascriptExecutor) d).executeScript(
                "return performance.getEntriesByType('resource').some(r => r.name.includes('/room?checkin='))")
                .equals(true));
    }

    public boolean disappears(By locator) {
        try {
            waitHidden(locator);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void waitForResult(List<WebElement> oldAlerts) {
        wait.until(d -> isVisible(CONFIRMED) || isCrashed()
                || alerts().stream().anyMatch(alert -> !oldAlerts.contains(alert)));
    }

    public boolean isVisible(By locator) {
        return driver.findElements(locator).stream().anyMatch(WebElement::isDisplayed);
    }

    public boolean isCrashed() {
        return isVisible(CRASH);
    }

    public List<WebElement> alerts() {
        return driver.findElements(ALERT);
    }

    public List<String> errors() {
        return driver.findElements(ALERT_ITEMS).stream().map(WebElement::getText).toList();
    }

    public String fieldValue(String placeholder) {
        return driver.findElement(field(placeholder)).getDomProperty("value");
    }

    public int pricePerNight() {
        return pounds(driver.findElement(PRICE_PER_NIGHT).getText());
    }

    public int priceLine(String label) {
        return pounds(driver.findElement(By.xpath(
                "//span[normalize-space()='" + label + "']/following-sibling::span")).getText());
    }

    private WebElement ready(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'})", element);
        return element;
    }

    private static int pounds(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }
}
