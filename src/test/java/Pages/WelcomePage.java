package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WelcomePage {

    WebDriver driver;
    WebElement addOrRemoveElementsButton;
    WebElement hovers;
    WebElement statusCodes;

    public WelcomePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getStatusCodes() {
        return driver.findElement(By.linkText("Status Codes"));
    }

    public WebElement getHovers() {
        return driver.findElement(By.linkText("Hovers"));
    }

    public WebElement getAddOrRemoveElementsButton() {
        return driver.findElement(By.linkText("Add/Remove Elements"));
    }

    public void clickOnStatusCodes(){
        getStatusCodes().click();
    }

    public void clickOnHovers(){
        getHovers().click();
    }

    public void clickOnAddOrRemoveElements(){

        getAddOrRemoveElementsButton().click();
    }
}
