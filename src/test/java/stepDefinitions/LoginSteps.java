package stepDefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import pages.HomePage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();
    HomePage homePage = new HomePage();

    @Given("user enters valid username and password")
    public void valid_login() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
    }

    @Given("user enters invalid username and password")
    public void invalid_login() {
        loginPage.enterUsername("wrong_user");
        loginPage.enterPassword("wrong_pass");
    }

    @When("user clicks login button")
    public void click_login() {
        loginPage.clickLogin();
    }

    @Then("user should be redirected to homepage")
    public void verify_homepage() {
        Assert.assertTrue(homePage.isOnInventoryPage());
    }

    @Then("error message should be displayed")
    public void verify_error() {
        Assert.assertTrue(loginPage.isErrorDisplayed());
    }
}
