package booking.steps;

import booking.driver.Browser;
import booking.pages.WebPage;
import booking.support.Variables;
import com.thoughtworks.gauge.Step;

import static org.assertj.core.api.Assertions.assertThat;

public class VerificationSteps {

    private static WebPage page() {
        return new WebPage(Browser.driver());
    }

    @Step("kiểm tra trang không bị sập")
    public void verifyNotCrashed() {
        assertThat(page().isCrashed())
                .withFailMessage("Trang bị sập, hiện \"This page couldn't load\" thay vì kết quả đặt phòng")
                .isFalse();
    }

    @Step("kiểm tra hiển thị <chữ>")
    public void verifyText(String text) {
        assertThat(page().isVisible(WebPage.text(text)))
                .withFailMessage("Không thấy \"%s\". Lỗi trên form: %s", text, page().errors()).isTrue();
    }

    @Step("kiểm tra không hiển thị <chữ>")
    public void verifyNoText(String text) {
        assertThat(page().isVisible(WebPage.text(text)))
                .withFailMessage("Trang đang hiện \"%s\"", text).isFalse();
    }

    @Step("kiểm tra danh sách không có phòng <phòng>")
    public void verifyRoomNotListed(String roomId) {
        assertThat(page().disappears(WebPage.bookNow(roomId)))
                .withFailMessage("Phòng %s đã có khách nhưng vẫn hiện trong danh sách", roomId).isTrue();
    }

    @Step("kiểm tra hiển thị khoảng ngày <ngày nhận> đến <ngày trả>")
    public void verifyDates(String checkIn, String checkOut) {
        verifyText(Variables.dateOf(checkIn) + " - " + Variables.dateOf(checkOut));
    }

    @Step("kiểm tra hiển thị button <chữ trên nút>")
    public void verifyButton(String label) {
        assertThat(page().isVisible(WebPage.button(label))).as("Hiển thị button " + label).isTrue();
    }

    @Step("kiểm tra ô <ô> có giá trị <giá trị>")
    public void verifyField(String field, String value) {
        assertThat(page().fieldValue(field)).as("Giá trị của ô " + field).isEqualTo(Variables.valueOf(value));
    }

    @Step("kiểm tra có thông báo lỗi")
    public void verifyHasError() {
        assertThat(page().errors()).as("Thông báo lỗi trên form").isNotEmpty();
    }

    @Step("kiểm tra không có thông báo lỗi")
    public void verifyNoError() {
        assertThat(page().errors()).as("Thông báo lỗi trên form").isEmpty();
    }

    @Step("kiểm tra chỉ có thông báo lỗi <lỗi>")
    public void verifyOnlyError(String message) {
        assertThat(page().errors()).as("Thông báo lỗi trên form").containsExactly(message);
    }

    @Step("kiểm tra dòng giá <tên dòng> là <số tiền>")
    public void verifyPriceLine(String label, int amount) {
        assertThat(page().priceLine(label)).as(label).isEqualTo(amount);
    }

    @Step("kiểm tra dòng giá <tên dòng> bằng giá một đêm nhân <số đêm> cộng <phí 1> cộng <phí 2>")
    public void verifyTotal(String label, int nights, int fee1, int fee2) {
        verifyPriceLine(label, page().pricePerNight() * nights + fee1 + fee2);
    }
}
