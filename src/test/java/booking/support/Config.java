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

    public static String adminUsername() {
        return required("admin_username");
    }

    public static String adminPassword() {
        return required("admin_password");
    }

    private static String required(String key) {
        String value = System.getenv(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Thiếu cấu hình '" + key + "' trong thư mục env/default");
        }
        return value.trim();
    }
}
