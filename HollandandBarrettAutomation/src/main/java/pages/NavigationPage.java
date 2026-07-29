package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class NavigationPage {

    WebDriver driver;

    JavascriptExecutor js;

    public NavigationPage(WebDriver driver) {

        this.driver = driver;

        js = (JavascriptExecutor) driver;
    }

    public void navigateShop() {

        driver.navigate().to("https://www.hollandandbarrett.com/shop");

    }

    public void back() {

        driver.navigate().back();

    }

    public void forward() {

        driver.navigate().forward();

    }

    public void refresh() {

        driver.navigate().refresh();

    }

    public void scrollBottom() {

        js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

    }

    public void scrollTop() {

        js.executeScript("window.scrollTo(0,0)");

    }

}