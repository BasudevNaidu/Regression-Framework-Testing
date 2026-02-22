package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import factory.DriverFactory;

public class HomePage {

    WebDriver driver = DriverFactory.getDriver();

    By firstAddToCartBtn = By.xpath("(//button[text()='Add to cart'])[1]");
    By cartIcon = By.className("shopping_cart_link");

    public void addFirstProductToCart() {
        driver.findElement(firstAddToCartBtn).click();
    }

    public void clickCart() {
        driver.findElement(cartIcon).click();
    }

    public boolean isOnInventoryPage() {
        return driver.getCurrentUrl().contains("inventory");
    }
}



