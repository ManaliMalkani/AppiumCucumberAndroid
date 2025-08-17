package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    // Locator for username field (accessibility id)
    private static final String USERNAME_FIELD_ACCESSIBILITY_ID = "usercodeEditTextField";
    private static final String PASSWORD_FIELD_ACCESSIBILITY_ID = "passwordEditTextField";

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isLoginPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId(USERNAME_FIELD_ACCESSIBILITY_ID)
        )).isDisplayed();
    }
}
