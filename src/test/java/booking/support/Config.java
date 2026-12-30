package booking.support;

import java.time.Duration;

public final class Config {

    private Config() {
    }

    public static String baseUrl() {
        return required("base_url").replaceAll("/+$", "");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(required("headless"));
    }

    public static Duration timeout() {
        return Duration.ofSeconds(Long.parseLong(required("timeout_seconds")));
    }

    private static String required(String key) {
        String value = System.getenv(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Thiếu cấu hình '" + key + "' trong env/default/default.properties");
        }
        return value.trim();
    }
}
