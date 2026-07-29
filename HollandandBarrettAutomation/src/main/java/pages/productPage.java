package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class productPage {

    WebDriver driver;

    public productPage(WebDriver driver) {

        this.driver = driver;

    }

    By category =
By.xpath("//img[@src='https://dam.hollandandbarrettimages.co.uk/uk_ie/fns-food-hybrid-clp-page-new.png']");

    By firstProduct =
By.xpath("//div[@class='SearchContentContainer-module_contentContainer__BQSS1']//div[1]//a[1]//div[1]//div[1]//div[4]");

    By addBasket =
            By.id("add-to-basket-button");

    public void clickCategory() {

        driver.findElement(category).click();

    }

    public void clickProduct() {

        driver.findElement(firstProduct).click();

    }

    public void addBasket() {

        driver.findElement(addBasket).click();

    }

}