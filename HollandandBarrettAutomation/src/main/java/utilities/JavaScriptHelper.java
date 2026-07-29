package utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptHelper {

    WebDriver driver;

    JavascriptExecutor js;

    public JavaScriptHelper(WebDriver driver) {

        this.driver = driver;

        js = (JavascriptExecutor) driver;
    }

    public void scrollBottom() {

        js.executeScript(
                "window.scrollTo(0,document.body.scrollHeight);");

    }

    public void scrollTop() {

        js.executeScript("window.scrollTo(0,0);");

    }

    public void click(WebElement element) {

        js.executeScript("arguments[0].click();", element);

    }

}