package FlipkartPages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import FlipkartPages.BasePage;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    By phoneInput = By.xpath("//*[@id='container']//input[@type='text' and @maxlength='50']");
   // By otpButton = By.xpath("//*[@id='container']//button[contains(text(),'Request OTP') or contains(text(),'CONTINUE')]");
    By otpButton = By.xpath("//*[@id='container']//button[contains(text(),'Request OTP') or contains(text(),'CONTINUE')]");

    public LoginPage() {
        this.driver = BasePage.driver;
        this.wait = BasePage.wait;
    }

    public void enterPhoneNumber(String phoneNumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput)).sendKeys(phoneNumber);
    }

    public void clickRequestOTP() {
        wait.until(ExpectedConditions.elementToBeClickable(otpButton)).click();
    }
}
