package stepDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;

import utils.DriverManager;
import pages.CountryStoreSelectionPage;

public class CountrySelectionSteps {

    private CountryStoreSelectionPage countryStoreSelectionPage;


    @Step("user selects country and store")
    @Given("user selects country and store")
    public void userSelectsCountryAndStore() {
        countryStoreSelectionPage = new CountryStoreSelectionPage(DriverManager.getDriver());
        countryStoreSelectionPage.clickCountryDropdown();
        countryStoreSelectionPage.selectCountry("UAE");
        countryStoreSelectionPage.clickStoreListDropdown();
        countryStoreSelectionPage.selectStore("003 - City Center Deira");
    }
    @Step("user click on Continue Button")
    @When("user click on Continue Button")
    public void userClickOnContinueButton() {
        countryStoreSelectionPage.clickContinue();
    }
}
