package com.orangehrm.pages;

import com.orangehrm.selenium.SelfHealingWebDriver;
import org.openqa.selenium.WebDriver;

public class OrangeHRMLoginPage {
    private final SelfHealingWebDriver healingDriver;

    private static final String USERNAME_XPATH = "//input[@name='username']";
    private static final String PASSWORD_XPATH = "//input[@name='password']";
    private static final String LOGIN_BUTTON_XPATH = "//button[@type='submit']";

    public OrangeHRMLoginPage(WebDriver driver) {
        this.healingDriver = new SelfHealingWebDriver(driver);
    }

    public void login(String username, String password) throws InterruptedException {
        healingDriver.findElementWithHealing(USERNAME_XPATH, "username field").sendKeys(username);
        Thread.sleep(5000);
        healingDriver.findElementWithHealing(PASSWORD_XPATH, "password field").sendKeys(password);
        Thread.sleep(5000);
        healingDriver.findElementWithHealing(LOGIN_BUTTON_XPATH, "login button").click();
        Thread.sleep(5000);
    }
}
