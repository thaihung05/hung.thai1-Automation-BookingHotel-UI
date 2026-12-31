package booking.steps;

import booking.driver.Browser;
import booking.pages.WebPage;
import booking.support.CreatedBookings;
import booking.support.Variables;
import com.thoughtworks.gauge.Step;
import com.thoughtworks.gauge.Table;
import com.thoughtworks.gauge.TableRow;
import com.thoughtworks.gauge.datastore.ScenarioDataStore;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;

import java.util.List;

public class ActionSteps {

    private static final String OLD_ALERTS = "oldAlerts";

    private static WebPage page() {
        return new WebPage(Browser.driver());
    }

    @Step("mở đường dẫn <đường dẫn> với các giá trị <bảng>")
    public void openPath(String path, Table values) {
        for (TableRow row : values.getTableRows()) {
            path = path.replace("{" + row.getCell("tên") + "}", Variables.valueOf(row.getCell("giá trị")));
        }
        page().open(path);
    }

    @Step("mở trang chủ")
    public void openHome() {
        page().open("/");
        page().waitVisible(WebPage.bookNow("1"));
    }

    @Step("nhập ngày <nhãn> bằng <ngày>")
    public void typeDate(String label, String date) {
        page().typeDate(WebPage.inputOf(label), Variables.dateOf(date));
    }

    @Step("chờ trang trả danh sách phòng")
    public void waitForRooms() {
        page().waitForSearchResponse();
    }

    @Step("bấm Book now của phòng <phòng>")
    public void clickBookNow(String roomId) {
        page().click(WebPage.bookNow(roomId));
    }

    @Step("bấm vào button <chữ trên nút>")
    public void click(String label) {
        rememberAlerts();
        page().click(WebPage.button(label));
    }

    @Step("bấm đúp vào button <chữ trên nút>")
    public void doubleClick(String label) {
        rememberAlerts();
        page().doubleClick(WebPage.button(label));
    }

    @Step("nhập ô <ô> bằng <giá trị>")
    public void type(String field, String value) {
        page().type(WebPage.field(field), Variables.valueOf(value));
        CreatedBookings.rememberTyped(Variables.valueOf(value));
    }

    @Step("chờ hiển thị ô <ô>")
    public void waitForField(String field) {
        page().waitVisible(WebPage.field(field));
    }

    @Step("chờ ẩn ô <ô>")
    public void waitForFieldHidden(String field) {
        page().waitHidden(WebPage.field(field));
    }

    @Step("chờ hiển thị button <chữ trên nút>")
    public void waitForButton(String label) {
        page().waitVisible(WebPage.button(label));
    }

    @Step("chờ trang trả kết quả")
    @SuppressWarnings("unchecked")
    public void waitForResult() {
        page().waitForResult((List<WebElement>) ScenarioDataStore.get(OLD_ALERTS));
    }

    @Step("mở tab mới")
    public void openTab() {
        Browser.driver().switchTo().newWindow(WindowType.TAB);
    }

    @Step("chuyển sang tab <số thứ tự>")
    public void switchTab(int number) {
        List<String> tabs = List.copyOf(Browser.driver().getWindowHandles());
        Browser.driver().switchTo().window(tabs.get(number - 1));
    }

    private void rememberAlerts() {
        ScenarioDataStore.put(OLD_ALERTS, page().alerts());
    }
}
