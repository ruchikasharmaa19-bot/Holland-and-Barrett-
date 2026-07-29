package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class LaunchWebsiteTest extends BaseClass {

    @Test
    public void launchWebsite() throws Exception {

        String actualTitle = driver.getTitle();

        Assert.assertTrue(actualTitle.contains("Holland & Barrett"));
        Thread.sleep(10000);
        System.out.println("Website launched successfully.");

    }
}