package FlipkartPages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrowserPage {
    WebDriver driver;
    WebDriverWait wait;

    By searchBox = By.name("q");
    By flipkartLink = By.xpath("//h3[normalize-space()='Flipkart']");

    public BrowserPage() {
    	 this.driver = BasePage.driver;
         this.wait = BasePage.wait;
    }

    public void searchForFlipkart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).sendKeys("www.flipkart.com" + Keys.ENTER);
    }

    public void clickFlipkartLink() {
        wait.until(ExpectedConditions.elementToBeClickable(flipkartLink)).click();
    }
}

