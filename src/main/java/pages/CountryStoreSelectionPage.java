package pages;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class CountryStoreSelectionPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private static final By COUNTRY_DROPDOWN = AppiumBy.accessibilityId("countryInput");
    private static final By SEARCH_BAR = AppiumBy.accessibilityId("searchCountryEditText");
    private static final By CONTINUE_BUTTON = AppiumBy.accessibilityId("Continue");
    private static final String STORE_NAME_XPATH_TEMPLATE =
            "//android.view.ViewGroup[@content-desc='%s']/android.widget.TextView";
    private static final By STORE_LIST_DROPDOWN = By.xpath(
            "//android.view.ViewGroup[@content-desc='storeListDropdown']/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.TextView");

    public CountryStoreSelectionPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /* ==== Public API ==== */

    public void clickCountryDropdown() {
        waitAndClick(COUNTRY_DROPDOWN);
        // wait for the sheet's search bar to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_BAR));
    }

    /**
     * Robust selection:
     * 1) ensure sheet open
     * 2) attempt to find & click inside container
     * 3) scroll container with mobile: scrollGesture until found
     * 4) fallback: UiScrollable and swipe
     */
    public void selectCountry(String countryName) {
        ensureCountryListOpen();

        // 1) try direct visible click (fast path)
        if (clickIfVisibleGlobally(countryName)) {
            waitForSheetClose();
            System.out.println("✅ Selected country (fast path): " + countryName);
            return;
        }

        // 2) find the list container (RecyclerView / ScrollView / ListView)
        WebElement container = findListContainer();
        if (container != null) {
            boolean clicked = scrollContainerAndClick(container, countryName, 12);
            if (clicked) {
                waitForSheetClose();
                System.out.println("✅ Scrolled container and selected: " + countryName);
                return;
            }
        }


        // 3) fallback: UiScrollable (some app builds will respond to this)
        try {
            String uiScrollable = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
                    + "new UiSelector().description(\"" + countryName + "\").instance(0));";
            WebElement el = driver.findElement(AppiumBy.androidUIAutomator(uiScrollable));
            el.click();
            waitForSheetClose();
            System.out.println("✅ Selected via UiScrollable fallback: " + countryName);
            return;
        } catch (Exception ignored) {
        }

        // 4) final fallback: swipe loop and try find
        boolean foundBySwiping = swipeAndFind(countryName, 12);
        if (foundBySwiping) {
            waitForSheetClose();
            System.out.println("✅ Selected via swipe fallback: " + countryName);
            return;
        }

        takeScreenshot("select_country_failed_" + countryName);
        throw new NoSuchElementException("Could not find country: " + countryName);
    }

    public void searchCountry(String keyword) {
        ensureCountryListOpen();
        try {
            // Step 1: Find and type in the search bar
            WebElement searchBar = waitAndReturnElement(SEARCH_BAR);
            searchBar.clear();
            searchBar.sendKeys(keyword);

            // Step 2: Hide keyboard if present
            try {
                driver.hideKeyboard();
            } catch (Exception ignored) {
            }

            // Step 3: Wait for country to be visible (partial match)
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + keyword + "\")")));
            System.out.println("✅ Country selected: " + keyword);

        } catch (Exception e) {
            System.out.println("❌ searchCountry error: " + e.getMessage());
        }
    }

    public boolean isCountryPresentAfterSearch(String country) {
        ensureCountryListOpen();
        try {
            WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.TextView\").textContains(\"" + country + "\")")));
                    System.out.println("Founf");
            return el != null;
        } catch (Exception e) {
            return false;
        }
    }

    public String getSelectedCountry() {
        // wait for sheet to close if it's open, else read the field
        waitForSheetClose();
        WebElement field = waitAndReturnElement(COUNTRY_DROPDOWN);
        String txt = safeAttr(field, "text");
        if (txt == null || txt.isBlank()) txt = safeAttr(field, "content-desc");
        return txt != null ? txt.trim() : "";
    }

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

    /* ==== Helpers ==== */

    private void ensureCountryListOpen() {
        try {
            if (driver.findElements(SEARCH_BAR).isEmpty()) {
                waitAndClick(COUNTRY_DROPDOWN);
                wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_BAR));
                Thread.sleep(300); // allow sheet animation to finish
            }
        } catch (Exception ignored) {
        }
    }

    private boolean clickIfVisibleGlobally(String countryName) {
        // try accessibilityId (content-desc)
        try {
            List<WebElement> els = driver.findElements(AppiumBy.accessibilityId(countryName));
            for (WebElement e : els) {
                if (e.isDisplayed()) {
                    e.click();
                    return true;
                }
            }
        } catch (Exception ignored) {
        }

        // try text match
        try {
            List<WebElement> els = driver.findElements(By.xpath("//android.widget.TextView[contains(@text,'" + countryName + "')]"));
            for (WebElement e : els) {
                if (e.isDisplayed()) {
                    e.click();
                    return true;
                }
            }
        } catch (Exception ignored) {
        }

        // try ViewGroup content-desc
        try {
            List<WebElement> els = driver.findElements(By.xpath("//android.view.ViewGroup[@content-desc='" + countryName + "']"));
            for (WebElement e : els) {
                if (e.isDisplayed()) {
                    e.click();
                    return true;
                }
            }
        } catch (Exception ignored) {
        }

        return false;
    }

    /**
     * Find the list container inside the sheet. Strategy:
     * - look under the SEARCH_BAR's parent for RecyclerView/ScrollView/ListView
     * - fallback to searching globally for a RecyclerView or ScrollView
     */
    private WebElement findListContainer() {
        try {
            WebElement searchBar = driver.findElement(SEARCH_BAR);
            // try parent
            try {
                WebElement parent = searchBar.findElement(By.xpath(".."));
                List<WebElement> candidates = parent.findElements(By.xpath(".//androidx.recyclerview.widget.RecyclerView | .//android.widget.ScrollView | .//android.widget.ListView"));
                if (!candidates.isEmpty()) return candidates.get(0);
            } catch (Exception ignored) {
            }

            // fallback: global search
            List<WebElement> globalCandidates = driver.findElements(By.xpath("//androidx.recyclerview.widget.RecyclerView | //android.widget.ScrollView | //android.widget.ListView"));
            if (!globalCandidates.isEmpty()) return globalCandidates.get(0);
        } catch (Exception ignored) {
        }

        return null;
    }

    /**
     * Scroll the container element using mobile: scrollGesture until target text/content-desc is found and clicked.
     */
    private boolean scrollContainerAndClick(WebElement container, String countryName, int maxScrolls) {
        RemoteWebElement rem = (RemoteWebElement) container;
        String elementId = rem.getId();

        for (int i = 0; i < maxScrolls; i++) {
            // check inside container for matches
            try {
                // 1) content-desc (accessibilityId)
                List<WebElement> hits = container.findElements(By.xpath(".//*[@content-desc='" + countryName + "']"));
                if (!hits.isEmpty()) {
                    WebElement hit = hits.get(0);
                    if (hit.isDisplayed()) {
                        hit.click();
                        return true;
                    }
                }

                // 2) text match in child TextView
                hits = container.findElements(By.xpath(".//android.widget.TextView[contains(@text,'" + countryName + "')]"));
                if (!hits.isEmpty()) {
                    WebElement hit = hits.get(0);
                    if (hit.isDisplayed()) {
                        hit.click();
                        return true;
                    }
                }
            } catch (StaleElementReferenceException ignored) {
            }

            // not found yet -> scroll inside container
            Map<String, Object> params = new HashMap<>();
            params.put("elementId", elementId);
            params.put("direction", "down");
            params.put("percent", 0.75);
            try {
                Object res = driver.executeScript("mobile: scrollGesture", params);
                // result might be boolean on some servers; ignore and continue
            } catch (Exception ex) {
                // if scrollGesture fails, break and let caller fallback
                System.out.println("⚠️ scrollGesture failed inside container: " + ex.getMessage());
                return false;
            }
        }
        return false;
    }

    /**
     * Last-resort swipe across center of sheet then search again
     */
    private boolean swipeAndFind(String countryName, int maxSwipes) {
        int width = driver.manage().window().getSize().width;
        int height = driver.manage().window().getSize().height;
        int startX = width / 2;
        int startY = (int) (height * 0.65); // swipe inside lower sheet area
        int endY = (int) (height * 0.35);

        for (int i = 0; i < maxSwipes; i++) {
            // try find and click
            if (clickIfVisibleGlobally(countryName)) return true;

            // perform swipe
            try {
                Map<String, Object> params = new HashMap<>();
                params.put("startX", startX);
                params.put("startY", startY);
                params.put("endX", startX);
                params.put("endY", endY);
                params.put("duration", 600);
                driver.executeScript("mobile: swipe", params);
                Thread.sleep(300);
            } catch (Exception e) {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException ignored) {
                }
            }
        }
        return false;
    }

    private void waitForSheetClose() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(SEARCH_BAR));
        } catch (Exception ignored) {
        }
    }

    private WebElement waitAndReturnElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void waitAndClick(By locator) {
        WebElement element = waitAndReturnElement(locator);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    private String safeAttr(WebElement el, String name) {
        try {
            return el.getAttribute(name);
        } catch (Exception ignored) {
            return null;
        }
    }

    private void takeScreenshot(String fileName) {
        try {
            File screenshot = driver.getScreenshotAs(OutputType.FILE);
            File dest = new File("screenshots/" + fileName + ".png");
            FileUtils.copyFile(screenshot, dest);
            System.out.println("📸 screenshot saved: " + dest.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void scrollToElementByDesc(String desc) {
        String uiScrollable = "new UiScrollable(new UiSelector().scrollable(true))" + ".scrollIntoView(new UiSelector().description(\"" + desc + "\"));";
        driver.findElement(AppiumBy.androidUIAutomator(uiScrollable));
    }

    // Check if a country is present in the dropdown
    public boolean isCountryPresent(String countryName) {
        try {
            scrollToElementByDesc(countryName);
            // scroll if needed
            WebElement countryElement = driver.findElement(AppiumBy.accessibilityId(countryName));
            return countryElement.isDisplayed();
        } catch (Exception e) {
            System.out.println("❌ Could not find country: " + countryName);
            takeScreenshot("missing_" + countryName);
            return false;
        }
    }

    public void scrollAndSelectCountry(String countryName) {
        int maxScrolls = 10;
        boolean clicked = false;

        for (int i = 0; i < maxScrolls; i++) {
            try {
                WebElement countryElement = driver.findElement(AppiumBy.accessibilityId(countryName));

                // Get screen height
                Dimension screen = driver.manage().window().getSize();
                int screenHeight = screen.getHeight();

                // Get element location
                Point loc = countryElement.getLocation();
                int elemY = loc.getY();

                // Check if element is inside visible screen
                if (elemY > 0 && elemY < screenHeight) {
                    // Tap using coordinates instead of .click()
                    Dimension size = countryElement.getSize();
                    int centerX = loc.getX() + size.getWidth() / 2;
                    int centerY = loc.getY() + size.getHeight() / 2;

                    new TouchAction<>(driver)
                            .tap(PointOption.point(centerX, centerY))
                            .perform();

                    System.out.println("✅ Selected country: " + countryName);
                    clicked = true;
                    break;
                }
            } catch (NoSuchElementException e) {
                // ignore, we'll scroll
            }

            // Scroll down
            Dimension screen = driver.manage().window().getSize();
            int startX = screen.width / 2;
            int startY = (int) (screen.height * 0.7);
            int endY = (int) (screen.height * 0.3);

            new TouchAction<>(driver)
                    .press(PointOption.point(startX, startY))
                    .waitAction(WaitOptions.waitOptions(Duration.ofMillis(600)))
                    .moveTo(PointOption.point(startX, endY))
                    .release()
                    .perform();

            System.out.println("🔄 Scrolled once...");
        }

        if (!clicked) {
            System.err.println("❌ Could not find country: " + countryName);
        }
    }

    public boolean isCountryListEmpty() {
        // Get all TextView elements
        List<WebElement> countryElements = driver.findElements(
                AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.TextView\")")
        );

        // Filter out only displayed elements except the header ("Select Country")
        List<WebElement> filtered = countryElements.stream()
                .filter(WebElement::isDisplayed)
                .filter(e -> {
                    String text = e.getText();
                    return text != null && !text.trim().equalsIgnoreCase("Select Country");
                })
                .collect(Collectors.toList());

        System.out.println("DEBUG: Filtered elements = " + filtered.size());
        filtered.forEach(e -> System.out.println("DEBUG: Country Text = " + e.getText()));

        return filtered.isEmpty();
    }

    public boolean isSearchFieldVisible() {
        try {
            WebElement searchField = driver.findElement(SEARCH_BAR);
            return searchField.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean doAllCountriesHaveRadioButtons() {
        // Find all country rows (with content-desc as country name)
        List<WebElement> countryRows = driver.findElements(
                AppiumBy.xpath("//android.view.ViewGroup[@content-desc]")
        );

        System.out.println("DEBUG: Country rows found = " + countryRows.size());

        for (WebElement row : countryRows) {
            String countryName = row.getAttribute("content-desc");

            // Look for child ViewGroups (radio buttons)
            List<WebElement> radios = row.findElements(By.className("android.view.ViewGroup"));

            System.out.println("DEBUG: Country = " + countryName + " | Radio candidates = " + radios.size());

            if (radios.isEmpty()) {
                System.out.println("❌ No radio button found for: " + countryName);
                return false;
            }
        }

        return true;
    }


}










