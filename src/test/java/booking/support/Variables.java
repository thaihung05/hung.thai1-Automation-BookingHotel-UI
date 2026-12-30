package booking.support;

import com.thoughtworks.gauge.datastore.ScenarioDataStore;

import java.time.LocalDate;

public final class Variables {

    private Variables() {
    }

    public static void save(String name, Object value) {
        if (!name.startsWith(":SC_")) {
            throw new IllegalArgumentException("Tên biến phải bắt đầu bằng :SC_, đang là: " + name);
        }
        ScenarioDataStore.put(name, value.toString());
    }

    public static String valueOf(String param) {
        if (!param.startsWith(":SC_")) {
            return param;
        }
        Object value = ScenarioDataStore.get(param);
        if (value == null) {
            throw new IllegalStateException("Chưa lưu biến " + param);
        }
        return value.toString();
    }

    public static LocalDate dateOf(String param) {
        return LocalDate.parse(valueOf(param));
    }
}
