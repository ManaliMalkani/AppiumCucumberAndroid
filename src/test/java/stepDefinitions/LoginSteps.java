package stepDefinitions;

import io.cucumber.java.en.Then;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import pages.CountryStoreSelectionPage;
import pages.LoginPage;
import utils.DriverManager;

import static org.testng.AssertJUnit.assertTrue;

public class LoginSteps {

    private LoginPage loginPage;


    @Step("user is navigated to the login page")
    @Then("user is navigated to the login page")
    public void userIsNavigatedToTheLoginPage() {
        loginPage = new LoginPage(DriverManager.getDriver());
        assertTrue("Login page is not displayed", loginPage.isLoginPageDisplayed());
    }

}
