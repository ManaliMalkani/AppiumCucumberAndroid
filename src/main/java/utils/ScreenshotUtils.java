package utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;

public class ScreenshotUtils {
    public static void takeScreenshot(WebDriver driver, String stepName) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            // Attach screenshot to Allure with step name
            Allure.addAttachment(stepName, new ByteArrayInputStream(screenshot));

        } catch (Exception e) {
            System.err.println("❌ Failed to capture screenshot: " + e.getMessage());
        }
    }
}