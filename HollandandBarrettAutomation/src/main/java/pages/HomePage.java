package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {

        this.driver = driver;
    }

    By acceptCookies = By.id("onetrust-accept-btn-handler");

    By foodDrink =
            By.xpath("//a[contains(text(),'Food & Drink')]");

    public void acceptCookies() {

        driver.findElement(acceptCookies).click();
    }

    public void clickFoodAndDrink() {

        driver.findElement(foodDrink).click();
    }

}