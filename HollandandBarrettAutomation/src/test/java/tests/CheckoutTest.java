package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.CartPage;
import pages.HomePage;
import pages.productPage;

public class CheckoutTest extends BaseClass {

    @Test
    public void checkoutProduct() throws Exception {

        HomePage home = new HomePage(driver);

        productPage product = new productPage(driver);

        CartPage cart = new CartPage(driver);

        home.acceptCookies();

        Thread.sleep(2000);

        home.clickFoodAndDrink();

        Thread.sleep(3000);

        product.clickCategory();

        Thread.sleep(3000);

        product.clickProduct();

        Thread.sleep(3000);

        product.addBasket();

        Thread.sleep(3000);

        cart.goToCheckout();

        Assert.assertTrue(driver.getCurrentUrl().contains("basket"));

        System.out.println("Checkout page opened.");

    }

}