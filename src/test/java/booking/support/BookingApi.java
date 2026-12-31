package booking.support;

import org.openqa.selenium.json.Json;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.List;
import java.util.Map;

public class BookingApi {

    private static final Json JSON = new Json();

    private final HttpClient client = HttpClient.newBuilder().connectTimeout(Config.timeout()).build();
    private final String cookie;

    public BookingApi(String username, String password) throws IOException, InterruptedException {
        String body = JSON.toJson(Map.of("username", username, "password", password));
        HttpResponse<String> response = send(request("/api/auth/login")
                .header("Content-Type", "application/json").POST(BodyPublishers.ofString(body)));
        cookie = response.headers().firstValue("Set-Cookie")
                .orElseThrow(() -> new IOException("Đăng nhập admin không trả về cookie")).split(";")[0];
    }

    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> bookingsOf(int roomId) throws IOException, InterruptedException {
        HttpResponse<String> response = send(request("/api/booking?roomid=" + roomId).header("Cookie", cookie).GET());
        Map<String, Object> body = JSON.toType(response.body(), Json.MAP_TYPE);
        return (List<Map<String, Object>>) body.get("bookings");
    }

    public void delete(Object bookingId) throws IOException, InterruptedException {
        send(request("/api/booking/" + bookingId).header("Cookie", cookie).DELETE());
    }

    private HttpRequest.Builder request(String path) {
        return HttpRequest.newBuilder(URI.create(Config.baseUrl() + path)).timeout(Config.timeout());
    }

    private HttpResponse<String> send(HttpRequest.Builder request) throws IOException, InterruptedException {
        HttpResponse<String> response = client.send(request.build(), BodyHandlers.ofString());
        if (response.statusCode() / 100 != 2) {
            throw new IOException(response.request().method() + " " + response.uri().getPath()
                    + " trả về " + response.statusCode());
        }
        return response;
    }
}
