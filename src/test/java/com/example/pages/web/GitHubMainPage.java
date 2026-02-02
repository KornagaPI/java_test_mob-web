package com.example.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GitHubMainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // --- Локаторы ---
    private By searchButtonTrigger = By.cssSelector(".header-search-button");
    private By searchInput = By.id("query-builder-test");
    private By pricingLink = By.xpath("//a[contains(text(),'Pricing')]");
    private By logo = By.cssSelector("a.mr-lg-3");
    
    // ИСПРАВЛЕНИЕ 1: Ищем по тексту ссылки (надежнее для видимости)
    private By loginButton = By.linkText("Sign in");

    public GitHubMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void search(String query) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(searchButtonTrigger)).click();
        } catch (Exception e) {
            // Игнорируем, если поле уже открыто
        }
        
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(query);
        input.sendKeys(Keys.ENTER);
        
        // ИСПРАВЛЕНИЕ: Ждем не заголовок, а изменение URL
        // Это на 100% надежнее, чем гадать регистр букв в заголовке
        wait.until(ExpectedConditions.urlContains("q=" + query));
    }

    public void clickPricing() {
        wait.until(ExpectedConditions.elementToBeClickable(pricingLink)).click();
    }

    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }

    public boolean isLoginButtonVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton)).isDisplayed();
    }
}