package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class StatusCodePage {
    WebDriver driver;
    WebElement status200;
    WebElement status301;
    WebElement status404;
    WebElement status500;
    WebElement contentMessage;

    public StatusCodePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getStatus200() {
        return driver.findElement(By.linkText("200"));
    }

    public WebElement getStatus301() {
        return driver.findElement(By.linkText("301"));
    }

    public WebElement getStatus404() {
        return driver.findElement(By.linkText("404"));
    }

    public WebElement getStatus500() {
        return driver.findElement(By.linkText("500"));
    }

    public WebElement getContentMessage() {
        return driver.findElement(By.id("content"));
    }

    public void clickStatus200(){
        getStatus200().click();
    }

    public void clickStatus301(){
        getStatus301().click();
    }

    public void clickStatus404(){
        getStatus404().click();
    }

    public void clickStatus500(){
        getStatus500().click();
    }

    public String getTextFromContentMessage(){
        return getContentMessage().getText();
    }
}
