package FlipkartPages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PlaceOrder_DataDrivenPage {
    WebDriver driver;
    WebDriverWait wait;

    By nameInput = By.name("name");
    By phoneInput = By.name("phone");
    By pincodeInput = By.name("pincode");
    By localityInput = By.name("addressLine2");
    By addressInput = By.name("addressLine1");
    By landmarkInput = By.name("landmark");
    By alternatePhoneInput = By.name("alternatePhone");
    By emailInput = By.xpath("//input[@type='email']");
    By saveButton = By.xpath("//button[@type='button' and contains(@class,'_7Pd1Fp')]");
    By continueButton = By.xpath("//button[contains(@class,'_7Pd1Fp') and contains(text(),'Continue')]");
    By agreeTermsButton = By.xpath("//button[contains(@class,'_0ofT-K')]");

    public PlaceOrder_DataDrivenPage() {
        this.driver = BasePage.driver;
        this.wait = BasePage.wait;
    }

    public void enterCustomerDetails(String name, String phone, String pincode, String locality, String address, String landmark, String altPhone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput)).sendKeys(phone);
        wait.until(ExpectedConditions.visibilityOfElementLocated(pincodeInput)).sendKeys(pincode);
        wait.until(ExpectedConditions.visibilityOfElementLocated(localityInput)).sendKeys(locality);
        wait.until(ExpectedConditions.visibilityOfElementLocated(addressInput)).sendKeys(address);
        wait.until(ExpectedConditions.visibilityOfElementLocated(landmarkInput)).sendKeys(landmark);
        wait.until(ExpectedConditions.visibilityOfElementLocated(alternatePhoneInput)).sendKeys(altPhone);
    }

    public void scrollDown() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public void agreeTerms() {
        wait.until(ExpectedConditions.elementToBeClickable(agreeTermsButton)).click();
    }
}
