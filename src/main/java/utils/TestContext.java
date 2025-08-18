package utils;

import pages.LoginPage;
import pages.CountryStoreSelectionPage;


public class TestContext {

    private CountryStoreSelectionPage countryStoreSelectionPage;
    private LoginPage loginPage;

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
}