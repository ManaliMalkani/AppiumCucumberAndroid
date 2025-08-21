package stepDefinitions;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.*;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.DriverManager;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks {

    private AppiumDriver driver;

    @Before(order = 0)
    public void setUp() throws Exception {
        DriverManager.initializeDriver();
        driver = DriverManager.getDriver();   // ✅ get driver from DriverManager
        Allure.step("🚀 Driver initialized before scenario");
        System.out.println("Driver in Hooks: " + driver);
    }

    @After
    @Step("Closing app after scenario")
    public void tearDown() {
        DriverManager.quitDriver();
        Allure.step("✅ Driver closed after scenario");
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        try {
            if (DriverManager.getDriver() == null) {
                System.out.println("⚠️ Driver is NULL, screenshot skipped.");
                return;
            }

            // ✅ Screenshot capture
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);

            // ✅ Timestamp for uniqueness
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));

            // 📸 Attach screenshot
            Allure.getLifecycle().addAttachment(
                    "Screenshot [" + timestamp + "] - " + scenario.getName(),
                    "image/png",
                    "png",
                    screenshot
            );

            // 📝 Attach log text
            String logMessage = "Step executed in scenario: " + scenario.getName()
                    + " | Status: " + scenario.getStatus()
                    + " | Time: " + timestamp;

            Allure.addAttachment("Log [" + timestamp + "]", "text/plain",
                    new ByteArrayInputStream(logMessage.getBytes(StandardCharsets.UTF_8)), ".txt");

            System.out.println("✅ Screenshot + log attached for: " + scenario.getName());

        } catch (Exception e) {
            System.out.println("❌ Failed to attach screenshot/log: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
