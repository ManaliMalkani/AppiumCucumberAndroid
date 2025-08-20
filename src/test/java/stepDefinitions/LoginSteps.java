package stepDefinitions;

import io.cucumber.java.en.*;
import io.qameta.allure.Step;
import org.testng.Assert;
import pages.HomePage;
import pages.LoginPage;
import utils.TestContext;

import static org.testng.AssertJUnit.assertFalse;
import static org.testng.AssertJUnit.assertTrue;

public class LoginSteps {

    private final TestContext context;
    private final LoginPage loginPage;

    public LoginSteps(TestContext context) {
        this.context = context;
        this.loginPage = context.getLoginPage();  // ✅ get once
    }

    @Step("user is navigated to the login page")
    @Then("user is navigated to the login page")
    public void userIsNavigatedToTheLoginPage() {
        assertTrue("Login page is not displayed", loginPage.isLoginPageDisplayed());
    }

    @Step("the user enters a valid usercode {usercode}")
    @Given("the user enters a valid usercode {string}")
    public void theUserEntersAValidUsercode(String usercode) {
        loginPage.enterUsername(usercode);
    }
    @Step("the user enters a valid password {password}")
    @And("the user enters a valid password {string}")
    public void theUserEntersAValidPassword(String password) {
        loginPage.enterPassword(password);
    }


    @Step("the user taps on Login button")
    @When("the user taps on Login button")
    public void theUserTapsOnLoginButton() {
        HomePage homePage = loginPage.clickLoginButton();  // ✅ returns HomePage
        context.setHomePage(homePage);
    }
    @Step("the user leaves the usercode and password fields blank")
    @When("the user leaves the usercode and password fields blank")
    public void theUserLeavesTheUsercodeAndPasswordFieldsBlank() {
        loginPage.enterUsername("");
        loginPage.enterPassword("");
    }
    @Step("login button should be disable")
    @Then("login button should be disable")
    public void loginButtonShouldBeDisable() {
        assertFalse("Login button is disabled", loginPage.isLoginButtonDisabled());
    }
}
