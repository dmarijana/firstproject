package domaci_24_11;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Domaci_24_11 {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @BeforeMethod
    public void navigate(){
        driver.navigate().to("https://demoqa.com/login");
    }

    @Test
    public void loginWithCookies() throws InterruptedException {
        Cookie userID = new Cookie("userID", "Password@123");
        Cookie username = new Cookie("userName", "testUser");
        Cookie token = new Cookie("token", "token");
        Cookie expires = new Cookie("expires", "2025-12-31T23:59:59");

        driver.manage().addCookie(userID);
        driver.manage().addCookie(username);
        driver.manage().addCookie(token);
        driver.manage().addCookie(expires);

        driver.navigate().refresh();
        Assert.assertTrue(driver.findElement(By.id("submit")).isDisplayed());

        driver.manage().deleteAllCookies();
        driver.navigate().refresh();
        Assert.assertTrue(driver.findElement(By.id("login")).isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/login");
    }

    @AfterClass
    public void tearDown() {
            driver.quit();
    }
}
