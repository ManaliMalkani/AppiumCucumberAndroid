package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class CountryStoreSelectionPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // 🔹 Locators
    private static final By COUNTRY_DROPDOWN = AppiumBy.accessibilityId("countryInput");
    private static final By SEARCH_BAR = AppiumBy.accessibilityId("searchCountryEditText");
    private static final String STORE_NAME_XPATH_TEMPLATE =
            "//android.view.ViewGroup[@content-desc='%s']/android.widget.TextView";
    private static final By STORE_LIST_DROPDOWN = By.xpath(
            "//android.view.ViewGroup[@content-desc='storeListDropdown']/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.TextView");
    private static final By CONTINUE_BUTTON = AppiumBy.accessibilityId("Continue");

    // 🔹 Constructor
    public CountryStoreSelectionPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // 🔹 Country dropdown
    public void clickCountryDropdown() {
        waitAndClick(COUNTRY_DROPDOWN);
    }

    public void selectCountry(String countryName) {
        scrollToElementByDesc(countryName);
        waitAndClick(AppiumBy.accessibilityId(countryName));
    }

    public void searchCountry(String keyword) {
        try {
            WebElement searchBar = waitAndReturnElement(SEARCH_BAR);
            searchBar.clear();
            searchBar.sendKeys(keyword);
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//android.widget.TextView[contains(@text,'" + keyword + "')]")
            ));
            driver.hideKeyboard();

            List<WebElement> countries = driver.findElements(By.className("android.widget.TextView"));
            countries.forEach(c -> System.out.println("👉 Country option text: " + c.getText()));
        } catch (Exception e) {
            System.out.println("❌ Unable to search for country: " + keyword + " | " + e.getMessage());
        }
    }

    public boolean isCountryPresentAfterSearch(String country) {
        try {
            WebElement countryElement = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.TextView\").textContains(\"" + country + "\")"
                            )
                    )
            );
            System.out.println("✅ Found country: " + countryElement.getText());
            return true;
        } catch (Exception e) {
            System.out.println("❌ Country not found: " + country + " | " + e.getMessage());
            return false;
        }
    }

    public String getSelectedCountry() {
        return waitAndReturnElement(COUNTRY_DROPDOWN).getText();
    }

    // 🔹 Store dropdown
    public void clickStoreListDropdown() {
        waitAndClick(STORE_LIST_DROPDOWN);
    }

    public void selectStore(String storeName) {
        String finalXpath = String.format(STORE_NAME_XPATH_TEMPLATE, storeName);
        waitAndClick(By.xpath(finalXpath));
    }

    public LoginPage clickContinue() {
        waitAndClick(CONTINUE_BUTTON);
        return new LoginPage(driver);
    }

    // 🔹 Helpers
    private WebElement waitAndReturnElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void waitAndClick(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    private void scrollToElementByDesc(String desc) {
        String uiScrollable = "new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().description(\"" + desc + "\"));";
        driver.findElement(AppiumBy.androidUIAutomator(uiScrollable));
    }

    // Check if a country is present in the dropdown
    public boolean isCountryPresent(String countryName) {
        try {
            scrollToElementByDesc(countryName); // scroll if needed
            WebElement countryElement = driver.findElement(AppiumBy.accessibilityId(countryName));
            return countryElement.isDisplayed();
        } catch (Exception e) {
            System.out.println("❌ Could not find country: " + countryName);
            takeScreenshot("missing_" + countryName);
            return false;
        }
    }
    // 🔹 Optional: Screenshot helper
    private void takeScreenshot(String fileName) {
        File screenshot = driver.getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(screenshot, new File("screenshots/" + fileName + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
