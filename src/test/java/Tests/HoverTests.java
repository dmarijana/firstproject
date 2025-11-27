package Tests;

import Base.TestBase;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HoverTests extends TestBase {
    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://the-internet.herokuapp.com/");
    }

    @Test
    public void hoverOnElement(){
        welcomePage.clickOnHovers();
        hoverPage.hoverOnGetSlika();
        hoverPage.clickOnViewProfileText();
        Assert.assertEquals(driver.getCurrentUrl(), "https://the-internet.herokuapp.com/users/1");
        driver.navigate().back();
        //Asert da element ne postoji na stranici nakon povratka na Hovers stranicu
        boolean isPresent = false;
        try {
            isPresent = hoverPage.getViewProfileText().isDisplayed();
        } catch (Exception e) {
        }
        Assert.assertFalse(isPresent);
        Assert.assertEquals(driver.getCurrentUrl(), "https://the-internet.herokuapp.com/hovers");
    }
}
