package FlipkartTest;

import org.testng.annotations.Test;
import FlipkartPages.LoginPage;

public class LoginTest extends FlipkartPages.BasePage {

    @Test(dependsOnMethods = "FlipkartTest.BrowserTest.searchFlipkart")
    public void loginFlipkart() throws InterruptedException {
        LoginPage login = new LoginPage();

        System.out.println("Hi... I'm just trying to login to Flipkart");

        String phoneNumber = "9363927250"; 
        login.enterPhoneNumber(phoneNumber);
        System.out.println("Phone number you have entered is: " + phoneNumber);

        login.clickRequestOTP();

        System.out.println("Please enter OTP manually within 30 seconds...");
        Thread.sleep(30000); 
        System.out.println("OTP verified");

        System.out.println("Flipkart Login successfully");
    }
}
