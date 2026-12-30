package booking.support;

import booking.pages.RoomCalendar;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class FreeStayFinder {

    private static final int MAX_ATTEMPTS = 10;

    private final RoomCalendar calendar;

    public FreeStayFinder(RoomCalendar calendar) {
        this.calendar = calendar;
    }

    public LocalDate find(int roomId, int nights) {
        for (int attempt = 0; attempt < MAX_ATTEMPTS; attempt++) {
            LocalDate checkIn = randomCheckIn(nights);
            List<LocalDate> mustBeFree = checkIn.datesUntil(checkIn.plusDays(nights + 1)).toList();
            if (calendar.bookingsPerNight(roomId, mustBeFree).isEmpty()) {
                return checkIn;
            }
        }
        throw new IllegalStateException("Không tìm được khoảng ngày trống cho phòng " + roomId);
    }

    private LocalDate randomCheckIn(int nights) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        YearMonth month = YearMonth.now().plusMonths(random.nextInt(2, 14));
        return month.atDay(random.nextInt(2, month.lengthOfMonth() - nights + 1));
    }
}
