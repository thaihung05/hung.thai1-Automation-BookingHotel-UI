package booking.steps;

import booking.driver.Browser;
import booking.pages.RoomCalendar;
import booking.support.CreatedBookings;
import booking.support.FreeStayFinder;
import booking.support.Variables;
import com.thoughtworks.gauge.Gauge;
import com.thoughtworks.gauge.Step;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class CalendarSteps {

    private static RoomCalendar calendar() {
        return new RoomCalendar(Browser.driver());
    }

    @Step("chọn <số đêm> đêm còn trống của phòng <phòng> và lưu ngày nhận vào <biến 1>, ngày trả vào <biến 2>")
    public void chooseFreeNights(int nights, int roomId, String checkInVariable, String checkOutVariable) {
        LocalDate checkIn = new FreeStayFinder(calendar()).find(roomId, nights);
        save(checkInVariable, checkIn);
        save(checkOutVariable, checkIn.plusDays(nights));
        CreatedBookings.rememberStay(roomId, checkIn, checkIn.plusDays(nights));
    }

    @Step("tính ngày <ngày> cộng <số ngày> ngày và lưu vào <biến>")
    public void addDays(String date, int days, String variable) {
        save(variable, Variables.dateOf(date).plusDays(days));
    }

    @Step("kiểm tra lịch phòng <phòng> đã có khách từ <ngày nhận> đến <ngày trả>")
    public void verifyBooked(int roomId, String checkIn, String checkOut) {
        List<LocalDate> nights = nights(checkIn, checkOut);
        Map<LocalDate, Integer> bookings = calendar().bookingsPerNight(roomId, nights);
        assertThat(bookings.keySet()).as("Các đêm Unavailable trên lịch")
                .containsExactlyInAnyOrderElementsOf(nights);
        assertThat(bookings.values()).as("Mỗi đêm chỉ có một booking").containsOnly(1);
    }

    @Step("kiểm tra lịch phòng <phòng> còn trống từ <ngày nhận> đến <ngày trả>")
    public void verifyFree(int roomId, String checkIn, String checkOut) {
        assertThat(calendar().bookingsPerNight(roomId, nights(checkIn, checkOut)))
                .as("Các đêm Unavailable trên lịch").isEmpty();
    }

    private static List<LocalDate> nights(String checkIn, String checkOut) {
        return Variables.dateOf(checkIn).datesUntil(Variables.dateOf(checkOut)).toList();
    }

    private static void save(String variable, LocalDate date) {
        Variables.save(variable, date);
        Gauge.writeMessage(variable + " = " + date);
    }
}
