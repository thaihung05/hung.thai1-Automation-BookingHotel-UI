package booking.support;

import com.thoughtworks.gauge.datastore.ScenarioDataStore;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class CreatedBookings {

    private static final String STAY = "createdStay";
    private static final String TYPED = "createdTyped";

    private record Stay(int roomId, LocalDate from, LocalDate to) {
        boolean covers(Object date) {
            LocalDate day = LocalDate.parse(date.toString());
            return !day.isBefore(from) && !day.isAfter(to);
        }
    }

    private CreatedBookings() {
    }

    public static void rememberStay(int roomId, LocalDate from, LocalDate to) {
        ScenarioDataStore.put(STAY, new Stay(roomId, from, to));
    }

    public static void rememberTyped(String value) {
        Set<Object> values = typed();
        values.add(value);
        ScenarioDataStore.put(TYPED, values);
    }

    public static Integer roomId() {
        Stay stay = (Stay) ScenarioDataStore.get(STAY);
        return stay == null ? null : stay.roomId();
    }

    @SuppressWarnings("unchecked")
    public static boolean contains(Map<String, Object> booking) {
        Stay stay = (Stay) ScenarioDataStore.get(STAY);
        Map<String, Object> dates = (Map<String, Object>) booking.get("bookingdates");
        return ((Number) booking.get("roomid")).intValue() == stay.roomId()
                && stay.covers(dates.get("checkin")) && stay.covers(dates.get("checkout"))
                && typed().contains(booking.get("firstname"))
                && typed().contains(booking.get("lastname"));
    }

    @SuppressWarnings("unchecked")
    private static Set<Object> typed() {
        Object values = ScenarioDataStore.get(TYPED);
        return values == null ? new HashSet<>() : (Set<Object>) values;
    }
}
