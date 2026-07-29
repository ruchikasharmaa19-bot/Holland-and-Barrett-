package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.NavigationPage;

public class ScrollTest extends BaseClass {

    @Test
    public void scrollHomePage() throws InterruptedException {

        NavigationPage navigation = new NavigationPage(driver);
        HomePage home = new HomePage(driver);
        home.acceptCookies();
        navigation.scrollBottom();

        Thread.sleep(3000);

        navigation.scrollTop();

        Thread.sleep(3000);

        System.out.println("Scrolling completed.");

    }

}