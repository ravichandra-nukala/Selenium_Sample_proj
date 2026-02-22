package com.orangehrm.tests;

import com.orangehrm.pages.OrangeHRMLoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.Properties;
import java.io.FileInputStream;

public class LoginTest {
    private WebDriver driver;
    private OrangeHRMLoginPage loginPage;

    @BeforeMethod
    public void setUp() throws Exception {
        Properties props = new Properties();
        props.load(new FileInputStream("src/main/resources/config.properties"));
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get(props.getProperty("orangehrm.url"));
        driver.manage().window().maximize();
        loginPage = new OrangeHRMLoginPage(driver);
    }

    @Test
    public void testValidLogin() throws Exception {
        loginPage.login("Admin", "admin123");
        // Add assertion for dashboard title
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
