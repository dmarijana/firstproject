package Base;

import Pages.AddOrRemoveElementPage;
import Pages.HoverPage;
import Pages.StatusCodePage;
import Pages.WelcomePage;
import com.github.dockerjava.core.dockerfile.DockerfileStatement;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class TestBase {
    public WebDriver driver;
    public Actions actions;
    public WelcomePage welcomePage;
    public AddOrRemoveElementPage addOrRemoveElementPage;
    public HoverPage hoverPage;
    public StatusCodePage statusCodePage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        welcomePage = new WelcomePage(driver);
        addOrRemoveElementPage = new AddOrRemoveElementPage(driver);
        hoverPage = new HoverPage(driver, actions);
        statusCodePage = new StatusCodePage(driver);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
