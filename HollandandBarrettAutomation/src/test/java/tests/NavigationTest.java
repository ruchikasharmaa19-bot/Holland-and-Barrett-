package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.NavigationPage;

public class NavigationTest extends BaseClass {

    @Test
    public void browserNavigation() throws InterruptedException {

        NavigationPage navigation = new NavigationPage(driver);
        HomePage home = new HomePage(driver);
        home.acceptCookies();
        navigation.navigateShop();

        Thread.sleep(2000);

        navigation.back();

        navigation.forward();

        Thread.sleep(2000);
        navigation.back();
        
        Thread.sleep(2000);
        navigation.refresh();

        Thread.sleep(2000);

        System.out.println("Navigation completed successfully.");

    }

}