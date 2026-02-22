package stepDefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.HomePage;
import pages.CartPage;

public class CartSteps {

    HomePage homePage = new HomePage();
    CartPage cartPage = new CartPage();

    @Given("user is logged in")
    public void login_first() {
        // login handled in login feature or reuse
    }

    @When("user adds product to cart")
    public void add_product() {
        homePage.addFirstProductToCart();
        homePage.clickCart();
    }

    @Then("product should be visible in cart")
    public void verify_cart() {
        Assert.assertTrue(cartPage.isProductDisplayed());
    }
}
