package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.productPage;
import utilities.Screenshot;

public class AddProductTest extends BaseClass {

    @Test
    public void addProduct() throws Exception {

        HomePage home = new HomePage(driver);

        productPage product = new productPage(driver);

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

        Screenshot.capture(driver, "ProductAdded");

        System.out.println("Product added successfully.");

    }

}