package Tests;

import Base.TestBase;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class StatusCodeTests extends TestBase {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://the-internet.herokuapp.com/");
    }

    @Test
    public void statusCodes(){
        welcomePage.clickOnStatusCodes();
        statusCodePage.clickStatus200();
        Assert.assertTrue(statusCodePage.getTextFromContentMessage().contains("200 status code"));
        driver.navigate().back();
        statusCodePage.clickStatus301();
        Assert.assertTrue(statusCodePage.getTextFromContentMessage().contains("301 status code"));
        driver.navigate().back();
        statusCodePage.clickStatus404();
        Assert.assertTrue(statusCodePage.getTextFromContentMessage().contains("404 status code"));
        driver.navigate().back();
        statusCodePage.clickStatus500();
        Assert.assertTrue(statusCodePage.getTextFromContentMessage().contains("500 status code"));
        driver.navigate().back();
        Assert.assertEquals(driver.getCurrentUrl(), "https://the-internet.herokuapp.com/status_codes");
    }


}
