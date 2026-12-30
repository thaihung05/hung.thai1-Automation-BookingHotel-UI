package booking.pages;

import booking.support.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class RoomCalendar {

    private static final By MONTH_LABEL = By.cssSelector(".rbc-toolbar-label");
    private static final By NEXT_BUTTON = By.xpath("//div[contains(@class,'rbc-toolbar')]//button[.='Next']");
    private static final By WEEKS = By.cssSelector(".rbc-month-row");
    private static final By EVENT_ROWS = By.cssSelector(".rbc-row-content .rbc-row:has(> .rbc-row-segment)");
    private static final By SEGMENTS = By.cssSelector(".rbc-row-segment");
    private static final By BOOKED = By.cssSelector("[title='Unavailable']");
    private static final DateTimeFormatter MONTH_FORMAT = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);

    private final WebDriver driver;
    private final WebPage page;

    public RoomCalendar(WebDriver driver) {
        this.driver = driver;
        this.page = new WebPage(driver);
    }

    public Map<LocalDate, Integer> bookingsPerNight(int roomId, YearMonth month) {
        LocalDate today = LocalDate.now();
        page.open("/reservation/" + roomId + "?checkin=" + today + "&checkout=" + today.plusDays(1));
        page.waitVisible(WebPage.button("Reserve Now"));
        goTo(month);
        return readMonth(month);
    }

    private void goTo(YearMonth month) {
        WebDriverWait wait = new WebDriverWait(driver, Config.timeout());
        while (shownMonth().isBefore(month)) {
            YearMonth before = shownMonth();
            WebElement next = driver.findElement(NEXT_BUTTON);
            next.click();
            wait.until(d -> shownMonth().isAfter(before));
        }
    }

    private YearMonth shownMonth() {
        return YearMonth.parse(driver.findElement(MONTH_LABEL).getText(), MONTH_FORMAT);
    }

    private Map<LocalDate, Integer> readMonth(YearMonth month) {
        Map<LocalDate, Integer> result = new HashMap<>();
        LocalDate sunday = month.atDay(1).with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));
        for (WebElement week : driver.findElements(WEEKS)) {
            for (WebElement row : week.findElements(EVENT_ROWS)) {
                int column = 0;
                for (WebElement segment : row.findElements(SEGMENTS)) {
                    int width = columnsOf(segment);
                    if (!segment.findElements(BOOKED).isEmpty()) {
                        for (int i = 0; i < width; i++) {
                            result.merge(sunday.plusDays(column + i), 1, Integer::sum);
                        }
                    }
                    column += width;
                }
            }
            sunday = sunday.plusWeeks(1);
        }
        return result;
    }

    private static int columnsOf(WebElement segment) {
        String style = segment.getDomAttribute("style"); // ví dụ: flex-basis: 42.8571%; ...
        String percent = style.replaceAll("(?s).*flex-basis:\\s*([0-9.]+)%.*", "$1");
        return (int) Math.round(Double.parseDouble(percent) * 7 / 100);
    }

    public Map<LocalDate, Integer> bookingsPerNight(int roomId, List<LocalDate> nights) {
        Map<LocalDate, Integer> result = new HashMap<>();
        nights.stream().map(YearMonth::from).distinct()
                .forEach(month -> result.putAll(bookingsPerNight(roomId, month)));
        result.keySet().retainAll(nights);
        return result;
    }
}
