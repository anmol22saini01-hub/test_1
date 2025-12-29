package pageObjects;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;

public class Allure_Logger {

    // 🔹 Allure Log (Step + Text File Attachment)
    @Step("LOG: {message}")
    public void log(String message) {
        System.out.println("Allure Log: " + message);

        Allure.addAttachment("Log Message",
                "text/plain",
                new ByteArrayInputStream(message.getBytes(StandardCharsets.UTF_8)),
                "txt");
    }

    // 🔹 Add Screenshot to Allure
    @Step("Screenshot captured")
    public void screenshot(WebDriver driver) {
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment("Screenshot", new ByteArrayInputStream(screenshot));
    }

    // 🔹 Add Video to Allure (called after each @Test)
    @Step("Video Recorded")
    public void attachVideo(File videoFile) {
        try {
            byte[] videoBytes = FileUtils.readFileToByteArray(videoFile);

            Allure.addAttachment("Test Video", "video/mp4",
                    new ByteArrayInputStream(videoBytes), "mp4");

        } catch (Exception e) {
            Allure.addAttachment("Video Attachment Failed",
                    new ByteArrayInputStream(("Error attaching video: " + e.getMessage())
                            .getBytes(StandardCharsets.UTF_8)));
        }
    }
}
