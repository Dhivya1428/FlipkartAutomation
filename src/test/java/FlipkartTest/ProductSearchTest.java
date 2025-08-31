package FlipkartTest;

import org.testng.annotations.Test;

import FlipkartPages.BasePage;
import FlipkartPages.ProductSearchPage;

public class ProductSearchTest extends BasePage {

	
	@Test(dependsOnMethods = "FlipkartTest.Login_Adb_Test.loginWithOtpTest")
    public void searchProduct() throws InterruptedException {
        ProductSearchPage searchPage = new ProductSearchPage();

        searchPage.searchProduct("jbl earbuds");
        String productTitle = "JBL Wave Beam TWS, 32Hr Playtime, IP54, Smart Ambient & TalkThru Mode, App Bluetooth";
        searchPage.selectProductByTitle(productTitle);
        
    }
}
