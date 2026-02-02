package com.example.tests.web;

import com.example.pages.web.GitHubMainPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class GitHubWebTests {
    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        
        // Настройки для стабильной работы в WSL 
        options.addArguments("--headless=new"); 
        options.addArguments("--window-size=1920,1080"); 
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        // Притворяемся обычным браузером, чтобы не включалась мобильная версия
        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://github.com/");
    }

    @Test(description = "1. Поиск репозитория Selenium")
    public void testSearch() {
        GitHubMainPage page = new GitHubMainPage(driver);
        
        page.search("Selenium");
        
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Текущий URL: " + currentUrl);
        
        Assert.assertTrue(currentUrl.contains("Selenium"), "Поиск не сработал, URL не изменился!");
    }

    @Test(description = "2. Переход в раздел Pricing")
    public void testNavigation() {
        GitHubMainPage page = new GitHubMainPage(driver);
        page.clickPricing();
        
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("pricing"), "Не перешли на страницу цен!");
    }

    @Test(description = "3. Возврат на главную через лого")
    public void testLogoClick() {
        GitHubMainPage page = new GitHubMainPage(driver);
        
        page.clickPricing();
        
        page.clickLogo();
        
        String url = driver.getCurrentUrl();
        Assert.assertEquals(url, "https://github.com/", "Лого не вернуло на главную!");
    }

    @Test(description = "4. Проверка кнопки входа")
    public void testLoginButtonVisibility() {
        GitHubMainPage page = new GitHubMainPage(driver);
        Assert.assertTrue(page.isLoginButtonVisible(), "Кнопка Sign In не видна!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}