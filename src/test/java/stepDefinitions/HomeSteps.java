package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import pages.HomePage;
import utils.TestContext;

import static org.testng.AssertJUnit.assertTrue;

public class HomeSteps {

    private final TestContext context;
    private final HomePage homePage;

    public HomeSteps(TestContext context) {
        this.context = context;
        this.homePage = context.getHomePage();  // ✅ get once
    }

    @Then("the user should be navigated to the home screen")
    public void theUserShouldBeNavigatedToTheHomeScreen() {
        assertTrue("Home page is not displayed", homePage.isHomePageDisplayed());// ✅ save in context
    }
}
