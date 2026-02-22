package com.orangehrm.selenium;

import com.orangehrm.gemini.GeminiClient;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.NoSuchElementException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SelfHealingWebDriver {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public SelfHealingWebDriver(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement findElementWithHealing(String originalLocator, String purpose) {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(toBy(originalLocator)));
        } catch (Exception e) {
            System.out.println("Healing locator: " + originalLocator + " for " + purpose + " (heuristics)");

            // Heuristic attempts: try a set of candidate locators based on common patterns
            List<String> candidates = generateCandidates(originalLocator, purpose);
            for (String cand : candidates) {
                try {
                    List<WebElement> found = driver.findElements(toBy(cand));
                    if (found != null && !found.isEmpty()) {
                        System.out.println("Healed using candidate: " + cand);
                        return found.get(0);
                    }
                } catch (Exception ignored) {
                }
            }

            // Fallback to AI service (if available)
            try {
                String healedLocator = GeminiClient.generateLocator(originalLocator, driver.getPageSource(), purpose);
                return wait.until(ExpectedConditions.presenceOfElementLocated(toBy(healedLocator)));
            } catch (Exception ex) {
                throw new NoSuchElementException("Healing failed for " + originalLocator + " (tried " + candidates.size() + " heuristics)");
            }
        }
    }

    private List<String> generateCandidates(String originalLocator, String purpose) {
        List<String> list = new ArrayList<>();

        // Common password input candidates
        list.add("//input[@type='password']");
        list.add("//input[contains(translate(@name,'PASSWORD','password'),'pass')]");
        list.add("//input[contains(translate(@id,'PASSWORD','password'),'pass')]");
        list.add("//input[contains(translate(@placeholder,'PASSWORD','password'),'pass')]");
        list.add("//label[contains(translate(text(),'PASSWORD','password'),'pass')]/following::input[1]");

        // If original locator mentions username, try relative to username field
        if (originalLocator != null && originalLocator.toLowerCase().contains("user")) {
            list.add("//input[@name='username']/following::input[1]");
            list.add("(//input[contains(@type,'password')])[1]");
        }

        // If original is CSS selector, try converting to common XPath alternatives
        if (originalLocator != null && !originalLocator.startsWith("//") && !originalLocator.startsWith("(")) {
            // try treating as name or id
            list.add("//input[@name='" + originalLocator + "']");
            list.add("//input[@id='" + originalLocator + "']");
        }

        return list;
    }

    // Helper to convert string to By (simplified for XPath/CSS)
    private static org.openqa.selenium.By toBy(String locator) {
        if (locator.startsWith("//") || locator.startsWith("(//")) {
            return org.openqa.selenium.By.xpath(locator);
        }
        return org.openqa.selenium.By.cssSelector(locator);
    }
}
