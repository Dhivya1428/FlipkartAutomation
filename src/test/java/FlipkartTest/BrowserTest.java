package FlipkartTest;

import org.testng.annotations.Test;
import FlipkartPages.BasePage;

public class BrowserTest extends BasePage {

    @Test
    public void searchFlipkart() throws InterruptedException {
        FlipkartPages.BrowserPage google = new FlipkartPages.BrowserPage();
        google.searchForFlipkart();
        google.clickFlipkartLink();
        System.out.println("Welcome to Flipkart");
    }
}
