package stepDefinitions;


import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.DriverManager;
import utils.ScreenshotUtils;
import utils.StepListener;

import java.io.ByteArrayInputStream;

public class Hooks {

    @Before(order = 0)
    public void setUp() throws Exception {
        DriverManager.initializeDriver();
    }

    @After
    @Step("Closing app after scenario")
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @AfterStep
    public void addScreenshotAfterStep(io.cucumber.java.Scenario scenario) {
        ScreenshotUtils.takeScreenshot(DriverManager.getDriver(), scenario.getName());
    }
}