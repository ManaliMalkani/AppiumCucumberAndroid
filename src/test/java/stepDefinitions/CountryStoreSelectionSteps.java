package stepDefinitions;

import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pages.CountryStoreSelectionPage;
import pages.LoginPage;
import utils.DriverManager;
import utils.TestContext;

import java.util.List;

public class CountryStoreSelectionSteps {

    private final TestContext context;
    private final CountryStoreSelectionPage countryStoreSelectionPage;  // ✅ final since always initialized

    public CountryStoreSelectionSteps(TestContext context) {
        this.context = context;
        this.countryStoreSelectionPage = new CountryStoreSelectionPage((AndroidDriver) DriverManager.getDriver());
        context.setCountryStoreSelectionPage(this.countryStoreSelectionPage);
    }

    @Step("the user clicks on the Select Country dropdown")
    @Given("the user clicks on the Select Country dropdown")
    public void theUserClicksOnTheSelectCountryDropdown() {
        countryStoreSelectionPage.clickCountryDropdown();
    }

    @Then("the country list should be displayed with options")
    public void theCountryListShouldBeDisplayedWithOptions(io.cucumber.datatable.DataTable dataTable) {
        List<String> expectedCountries = dataTable.asList();

        for (String country : expectedCountries) {
            boolean found = context.getCountryStoreSelectionPage().isCountryPresent(country);

            Assert.assertTrue(
                    found,
                    "❌ Country not found in dropdown: " + country
            );
            System.out.println("✅ Country found in dropdown: " + country);
        }
    }

    @Step("user selects country")
    @Given("user selects country")
    public void userSelectsCountry() {
        countryStoreSelectionPage.clickCountryDropdown();
        countryStoreSelectionPage.selectCountry("UAE");
    }

    @When("the user selects {string} from the list")
    public void theUserSelectsFromTheList(String country) {
        countryStoreSelectionPage.selectCountry(country);
        //countryStoreSelectionPage.scrollAndSelectCountry(country);
    }

    @Then("{string} should be displayed as the selected country in the dropdown")
    public void shouldBeDisplayedAsTheSelectedCountryInTheDropdown(String expectedCountry) {
        String actualCountry = countryStoreSelectionPage.getSelectedCountry();
        Assert.assertEquals(
                actualCountry,
                expectedCountry,
                "❌ Selected country mismatch! Expected: " + expectedCountry + ", but found: " + actualCountry
        );
        System.out.println("✅ Country correctly displayed in dropdown: " + actualCountry);
    }

    @Step("user selects store")
    @Given("user selects store")
    public void userSelectStore() {
        countryStoreSelectionPage.clickStoreListDropdown();
        countryStoreSelectionPage.selectStore("003 - City Center Deira");
    }

    @Step("user click on Continue Button")
    @When("user click on Continue Button")
    public void userClickOnContinueButton() {
        LoginPage loginPage = countryStoreSelectionPage.clickContinue();  // ✅ returns LoginPage
        context.setLoginPage(loginPage);  // ✅ save in context
    }

    @Step("the user types {string} in the search bar")
    @When("the user types {string} in the search bar")
    public void theUserTypesInTheSearchBar(String keyword) {
        countryStoreSelectionPage.searchCountry(keyword);
    }

    @Then("the country list should filter and show {string}")
    public void theCountryListShouldFilterAndShow(String expectedCountry) {
        //countryStoreSelectionPage.waitUntilCountryIsVisible(expectedCountry);
         boolean found = countryStoreSelectionPage.isCountryPresentAfterSearch(expectedCountry);

        Assert.assertTrue(
                found,
                "Expected country found after search: " + expectedCountry
        );
        System.out.println("✅ Search successful, found: " + expectedCountry);
    }

    @Then("no countries should be displayed")
    public void noCountriesShouldBeDisplayed() {
        boolean empty = countryStoreSelectionPage.isCountryListEmpty();

        Assert.assertTrue(
                empty,
                "❌ Expected no countries to be displayed, but list is not empty!"
        );
        System.out.println("✅ Verified no countries are displayed");
    }

    @Then("the search field should be visible")
    public void theSearchFieldShouldBeVisible() {
        boolean visible = countryStoreSelectionPage.isSearchFieldVisible();
        Assert.assertTrue(visible, "❌ Search field is NOT visible on the country dropdown!");
        System.out.println("✅ Search field is visible.");
    }

    @Then("each country option should have a radio button")
    public void eachCountryOptionShouldHaveARadioButton() {
        boolean result = countryStoreSelectionPage.doAllCountriesHaveRadioButtons();
        Assert.assertTrue(result, "❌ Some country options are missing radio buttons!");
        System.out.println("✅ All country options have radio buttons.");
    }
}
