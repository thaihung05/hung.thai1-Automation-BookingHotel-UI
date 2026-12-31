package booking.steps;

import booking.support.BookingApi;
import booking.support.Config;
import booking.support.CreatedBookings;
import com.thoughtworks.gauge.Gauge;
import com.thoughtworks.gauge.Step;

import java.util.Map;

public class TeardownSteps {

    @Step("xóa các booking do scenario vừa tạo")
    public void deleteCreatedBookings() {
        Integer roomId = CreatedBookings.roomId();
        if (roomId == null) {
            return;
        }
        try {
            BookingApi api = new BookingApi(Config.adminUsername(), Config.adminPassword());
            int deleted = 0;
            for (Map<String, Object> booking : api.bookingsOf(roomId)) {
                if (CreatedBookings.contains(booking)) {
                    api.delete(booking.get("bookingid"));
                    deleted++;
                }
            }
            Gauge.writeMessage("Đã xóa " + deleted + " booking của scenario này");
        } catch (Exception e) {
            Gauge.writeMessage("CẢNH BÁO: chưa xóa được booking của scenario này. " + e.getMessage());
        }
    }
}
