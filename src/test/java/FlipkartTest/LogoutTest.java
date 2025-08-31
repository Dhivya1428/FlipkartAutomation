package FlipkartTest;

import org.testng.annotations.Test;

import FlipkartPages.BasePage;
import FlipkartPages.LogoutPage;


public class LogoutTest extends BasePage {

    @Test(dependsOnMethods = "FlipkartTest.PlaceOrder_DataDrivenTest.enterCustomerDetails")
    public void logout() throws InterruptedException {
        LogoutPage logoutPage = new LogoutPage();

        logoutPage.goToHomePage();
        Thread.sleep(2000);  // 
        logoutPage.printAllLinks();
        logoutPage.logout();
    }
}
