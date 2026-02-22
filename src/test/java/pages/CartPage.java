package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import factory.DriverFactory;

public class CartPage {

    WebDriver driver = DriverFactory.getDriver();

    By cartItem = By.className("inventory_item_name");

    public boolean isProductDisplayed() {
        return driver.findElement(cartItem).isDisplayed();
    }
}
