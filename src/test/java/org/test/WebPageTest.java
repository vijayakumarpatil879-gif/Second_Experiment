package org.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WebPageTest {

    WebDriver driver;

    @BeforeTest
    public void openBrowser() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://vijayakumarpatil879-gif.github.io/Second_Experiment/");
    }

    @Test
    public void titleValidationTest() {
        String actual = driver.getTitle();
        System.out.println("Page Title: " + actual);
        Assert.assertEquals(actual, "My Simple Website");
    }

    @AfterTest
    public void closeBrowser() {
        driver.quit();
    }
}