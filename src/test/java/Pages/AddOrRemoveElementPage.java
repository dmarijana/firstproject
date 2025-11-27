package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AddOrRemoveElementPage {

    WebDriver driver;
    WebElement addButton;
    WebElement deleteButton;

    public AddOrRemoveElementPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getAddButton() {
        return driver.findElement(By.xpath("//button[text()='Add Element']"));
    }

    public WebElement getDeleteButton() {
        return driver.findElement(By.className("added-manually"));
    }




    public void clickOnAddButton(){
        getAddButton().click();
    }

    public void clickOnDeleteButton(){
        getDeleteButton().click();
    }


}
