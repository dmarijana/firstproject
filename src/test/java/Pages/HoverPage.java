package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HoverPage {

    WebDriver driver;
    Actions actions;
    WebElement slika;
    WebElement viewProfileText;

    public HoverPage(WebDriver driver, Actions actions) {
        this.driver = driver;
        this.actions = new Actions(driver);     }

    public WebElement getSlika() {
        return driver.findElement(By.className("figure"));
    }

    public WebElement getViewProfileText() {
        return driver.findElement(By.linkText("View profile"));
    }

    public void hoverOnGetSlika(){
        actions.moveToElement(getSlika()).perform();
    }

    public void clickOnViewProfileText(){
        getViewProfileText().click();
    }
}
