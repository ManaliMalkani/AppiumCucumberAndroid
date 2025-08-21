package utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.io.File;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static AppiumDriver driver;  // ✅ use generic AppiumDriver so it works with screenshots & future iOS

    public static void initializeDriver() throws Exception {
        if (driver == null) { // ✅ avoid re-initializing driver
            File app = new File("src/test/resources/app/EVSapp.apk");

            UiAutomator2Options options = new UiAutomator2Options()
                    .setDeviceName("emulator-5554")
                    .setPlatformName("Android")
                    .setAutomationName("UiAutomator2")  // ✅ case-sensitive
                    .setApp(app.getAbsolutePath())
                    .setAppPackage("com.maf.evs")
                    .setAppActivity(".SplashActivity");
            //.setNoReset(true); // optional

            // ⚠️ Important: Appium 2.x default endpoint is `/` not `/wd/hub`
            URL appiumServerURL = new URL("http://127.0.0.1:4723/");

            driver = new AndroidDriver(appiumServerURL, options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("✅ Driver initialized: " + driver);
        }
    }

    public static AppiumDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("❌ Driver not initialized. Call initializeDriver() first.");
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
            System.out.println("✅ Driver quit successfully.");
        }
    }
}
