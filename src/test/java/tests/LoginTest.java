package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pages.LoginPage;



public class LoginTest {

    @Test
    public void loginTest() {

        // Launch browser
        WebDriver driver = new ChromeDriver();

        // Open URL
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

        // Create object of LoginPage
        LoginPage lp = new LoginPage(driver);

        // Perform actions
        lp.enterUsername("standard_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();

        // Close browser
        driver.quit();
    }
}