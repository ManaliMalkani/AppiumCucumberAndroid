package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    // Locator for username field (accessibility id)
    private static final String USERNAME_FIELD_ACCESSIBILITY_ID = "usercodeEditTextField";
    private static final String PASSWORD_FIELD_ACCESSIBILITY_ID = "passwordEditTextField";
    private static final String LOGIN_BUTTON_ACCESSIBILITY_ID   = "Login"; // using content-desc="Login"

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isLoginPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId(USERNAME_FIELD_ACCESSIBILITY_ID)
        )).isDisplayed();
    }

    public boolean isLoginButtonDisabled() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId(LOGIN_BUTTON_ACCESSIBILITY_ID)
        )).isEnabled();
    }

    // ✅ Function to enter username using Appium
    public void enterUsername(String username) {
        WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.accessibilityId(USERNAME_FIELD_ACCESSIBILITY_ID)
                )
        );
        usernameField.clear();      // clears any existing text
        usernameField.sendKeys(username); // enters username
    }

    public void enterPassword(String password) {
        WebElement passwordField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.accessibilityId(PASSWORD_FIELD_ACCESSIBILITY_ID)
                )
        );
        passwordField.clear();      // clears any existing text
        passwordField.sendKeys(password); // enters username
    }

    // ✅ Click Login button
    public HomePage clickLoginButton() {
        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId(LOGIN_BUTTON_ACCESSIBILITY_ID)
                )
        );
        loginButton.click();
        return new HomePage(driver);
    }
}
