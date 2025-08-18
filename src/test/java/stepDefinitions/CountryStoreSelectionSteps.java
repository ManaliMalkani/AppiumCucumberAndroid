package stepDefinitions;

import io.cucumber.java.en.*;
import io.qameta.allure.Step;
import pages.CountryStoreSelectionPage;
import pages.LoginPage;
import utils.DriverManager;
import utils.TestContext;

public class CountryStoreSelectionSteps {

    private final TestContext context;
    private final CountryStoreSelectionPage countryStoreSelectionPage;  // ✅ final since always initialized

    public CountryStoreSelectionSteps(TestContext context) {
        this.context = context;
        this.countryStoreSelectionPage = new CountryStoreSelectionPage(DriverManager.getDriver());
        context.setCountryStoreSelectionPage(this.countryStoreSelectionPage);
    }

    @Step("user selects country and store")
    @Given("user selects country and store")
    public void userSelectsCountryAndStore() {
        countryStoreSelectionPage.clickCountryDropdown();
        countryStoreSelectionPage.selectCountry("UAE");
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
