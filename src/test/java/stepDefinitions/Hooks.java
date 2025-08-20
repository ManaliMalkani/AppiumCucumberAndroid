package stepDefinitions;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.*;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.DriverManager;

import java.io.ByteArrayInputStream;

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
    public void takeScreenshotAfterStep(Scenario scenario) {
        if (driver != null) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("📸 Screenshot - " + scenario.getName(),
                    new ByteArrayInputStream(screenshot));
        }
    }
}
