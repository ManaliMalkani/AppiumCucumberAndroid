package utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class DriverManager {
    public static AndroidDriver driver;

    public static void initializeDriver() throws Exception {

        File app = new File("src/test/resources/app/EVSapp.apk");
        DesiredCapabilities cap = new DesiredCapabilities();
        cap.setCapability("deviceName", "Test");
        cap.setCapability("platformName", "Android");
        cap.setCapability("automationName", "uiautomator2");
        cap.setCapability("platformVersion", "14");
        cap.setCapability("app", app.getAbsolutePath());
        cap.setCapability("appPackage", "com.maf.evs");
        cap.setCapability("appActivity", "com.maf.evs.SplashActivity");

        URL appiumServerURL = new URL("http://127.0.0.1:4723/");
        driver = new AndroidDriver(appiumServerURL, cap);
    }


    public static AndroidDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
