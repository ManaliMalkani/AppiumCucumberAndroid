package stepDefinitions;

import io.cucumber.java.en.*;
import io.qameta.allure.Step;
import pages.HomePage;
import pages.LoginPage;
import utils.TestContext;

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

    @When("the user taps on Login button")
    public void theUserTapsOnLoginButton() {
        HomePage homePage = loginPage.clickLoginButton();  // ✅ returns HomePage
        context.setHomePage(homePage);
    }
}
