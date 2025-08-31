package FlipkartTest;

import FlipkartPages.BasePage;
import FlipkartPages.Login_Adb;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Login_Adb_Test extends BasePage {

    @Test
    public void loginWithOtpTest() throws Exception {
        Login_Adb loginPage = new Login_Adb();

        driver.manage().deleteAllCookies();
        driver.navigate().refresh();

        loginPage.clickLoginButton();
        System.out.println("Just Login");
        
        loginPage.enterMobileNumber("9003707881");
        loginPage.clickRequestOtp();

        Thread.sleep(20000); 

        String otp = Login_Adb.getOTP();
        Assert.assertNotNull(otp, "OTP retrieval failed!");
        System.out.println("OTP Received " + otp);
      
        loginPage.enterOTP(otp);
        loginPage.clickVerify();
        System.out.println("Login Successfully");
    }
}
