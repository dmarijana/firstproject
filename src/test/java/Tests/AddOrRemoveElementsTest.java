package Tests;

import Base.TestBase;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddOrRemoveElementsTest extends TestBase {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://the-internet.herokuapp.com/");
    }

    @Test
    public void addOrRemoveElement() {
        welcomePage.clickOnAddOrRemoveElements();
        addOrRemoveElementPage.clickOnAddButton();
        addOrRemoveElementPage.clickOnDeleteButton();

        //Asert da element ne postoji na stranici nakon kliktanja Delete dugmeta
        boolean isPresent = false;
        try {
            isPresent = addOrRemoveElementPage.getDeleteButton().isDisplayed();
        } catch (Exception e) {
        }
        Assert.assertFalse(isPresent);
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://the-internet.herokuapp.com/add_remove_elements/");
    }
}
