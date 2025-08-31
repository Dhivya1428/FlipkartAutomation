package FlipkartTest;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;
import FlipkartPages.BasePage;

public class BaseTest extends BasePage {

    @BeforeSuite
    public void launchBrowser() {
        initializeBrowser();
        System.out.println("Browser Initialised");
    }

//    @AfterSuite
//    public void tearDown() {
//        closeBrowser();
//        System.out.println("Browser Closed");
//    }
}

   