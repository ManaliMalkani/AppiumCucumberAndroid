package stepDefinitions;

import io.appium.java_client.android.AndroidDriver;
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
}
