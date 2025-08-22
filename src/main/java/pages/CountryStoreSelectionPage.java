package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class CountryStoreSelectionPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    // ✅ Locators
    private static final String COUNTRY_LIST_DROPDOWN_ID = "countryInput";
    private static final String STORE_LIST_DROPDOWN_XPATH =
            "//android.view.ViewGroup[@content-desc='storeListDropdown']/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.TextView";

    private static final String STORE_NAME_XPATH =
            "//android.view.ViewGroup[@content-desc='%s']/android.widget.TextView";

    private static final String CONTINUE_BUTTON_XPATH =
            "//android.view.ViewGroup[@content-desc='Continue']/android.widget.TextView";

    // ✅ Constructor
    public CountryStoreSelectionPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ✅ Wait for dropdown to be visible
    public void waitForCountryDropdown() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId(COUNTRY_LIST_DROPDOWN_ID)
        ));
    }

    // ✅ Get dropdown element
    private WebElement getCountryDropdown() {
        return driver.findElement(AppiumBy.accessibilityId(COUNTRY_LIST_DROPDOWN_ID));
    }

    // ✅ Click dropdown
    public void clickCountryDropdown() {
        waitForCountryDropdown();
        getCountryDropdown().click();
    }

    // ✅ Scroll and select a country by AccessibilityId
    public void selectCountry(String countryName) {
        scrollToCountry(countryName);
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.accessibilityId(countryName)
        )).click();
    }

    public String getSelectedCountry() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("countryInput")   // same as dropdown id
        ));
        return element.getText();
    }

    // ✅ Scroll to check if a country is present
    public boolean isCountryPresent(String countryName) {
        try {
            scrollToCountry(countryName);
            WebElement element = driver.findElement(AppiumBy.accessibilityId(countryName));
            return element.isDisplayed();
        } catch (Exception e) {
            System.out.println("❌ Could not find country: " + countryName);
            // Screenshot for debugging
            File screenshot = driver.getScreenshotAs(OutputType.FILE);
            try {
                FileUtils.copyFile(screenshot, new File("screenshots/missing_" + countryName + ".png"));
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
            return false;
        }
    }

    // 🔹 Reusable scroll method
    private void scrollToCountry(String countryName) {
        String uiScrollable = "new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().description(\"" + countryName + "\"));";

        try {
            driver.findElement(AppiumBy.androidUIAutomator(uiScrollable));
        } catch (Exception e) {
            // Retry once in case of lazy loading
            driver.findElement(AppiumBy.androidUIAutomator(uiScrollable));
        }
    }

    public void clickStoreListDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath(STORE_LIST_DROPDOWN_XPATH)
        )).click();
    }

    public void selectStore(String storeName) {
        String finalXpath = String.format(STORE_NAME_XPATH, storeName);
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath(finalXpath)
        )).click();
    }

    public LoginPage clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath(CONTINUE_BUTTON_XPATH)
        )).click();
        return new LoginPage(driver);
    }
}
