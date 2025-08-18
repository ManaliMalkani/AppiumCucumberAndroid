package utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class DriverManager {
    private static AndroidDriver driver;

    public static void initializeDriver() throws Exception {
        File app = new File("src/test/resources/app/EVSapp.apk");

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("emulator-5554")
                .setPlatformName("Android")
                .setAutomationName("uiautomator2")
                .setApp(app.getAbsolutePath())
                .setAppPackage("com.maf.evs")
                .setAppActivity(".SplashActivity"); // ✅ note the dot
                //.setNoReset(true); // optional

        URL appiumServerURL = new URL("http://127.0.0.1:4723/"); // ✅ add /wd/hub
        driver = new AndroidDriver(appiumServerURL, options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public static AndroidDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
