package booking.driver;

import com.thoughtworks.gauge.screenshot.CustomScreenshotWriter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public class BrowserScreenshot implements CustomScreenshotWriter {

    @Override
    public String takeScreenshot() {
        String fileName = "screenshot-" + UUID.randomUUID() + ".png";
        Path file = Path.of(System.getenv("gauge_screenshots_dir"), fileName);
        byte[] image = Browser.isOpen()
                ? ((TakesScreenshot) Browser.driver()).getScreenshotAs(OutputType.BYTES)
                : new byte[0];
        try {
            Files.write(file, image);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return fileName;
    }
}
