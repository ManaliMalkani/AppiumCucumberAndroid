package utils;

import pages.HomePage;
import pages.LoginPage;
import pages.CountryStoreSelectionPage;


public class TestContext {

    private CountryStoreSelectionPage countryStoreSelectionPage;
    private LoginPage loginPage;
    private HomePage homePage;

    public CountryStoreSelectionPage getCountryStoreSelectionPage() {
        return countryStoreSelectionPage;
    }

    public void setCountryStoreSelectionPage(CountryStoreSelectionPage page) {
        this.countryStoreSelectionPage = page;
    }

    public LoginPage getLoginPage() {
        return loginPage;
    }

    public void setLoginPage(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    public HomePage getHomePage() {
        return homePage;
    }

    public void setHomePage(HomePage homePage) {
        this.homePage = homePage;
    }
}