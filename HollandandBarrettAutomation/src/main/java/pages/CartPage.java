package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {

        this.driver = driver;
    }

    By checkout =
            By.xpath("//a[contains(text(),'Go to checkout')]");

    public void goToCheckout() {

        driver.findElement(checkout).click();
        
    }
    

    }

