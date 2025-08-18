package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class CountryStoreSelectionPage {


        private AndroidDriver driver;
        private WebDriverWait wait;

        // ✅ Locators
        private final String COUNTRY_LIST_DROPDOWN_ID = "countryInput";
        private static final String COUNTRY_XPATH = "//android.view.ViewGroup[@content-desc='%s']";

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

        // ✅ Select a country by visible text (requires content-desc or text for country items)
        public void selectCountry(String countryName) {
            String finalXpath = String.format(COUNTRY_XPATH, countryName);
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.xpath(finalXpath)
            )).click();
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
