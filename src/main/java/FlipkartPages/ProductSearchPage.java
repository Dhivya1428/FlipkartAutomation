package FlipkartPages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductSearchPage {
    WebDriver driver;
    WebDriverWait wait;

    public ProductSearchPage() {
        this.driver = BasePage.driver;
        this.wait = BasePage.wait;
    }
    
    By searchBox = By.xpath("//input[@title='Search for Products, Brands and More']");

    public void searchProduct(String productName) {
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        search.sendKeys(productName + Keys.ENTER);
        BasePage.currentWindow = driver.getWindowHandle();
    }

    public void selectProductByTitle(String title) {
        By productLink = By.xpath("//a[@title='" + title + "']");
        wait.until(ExpectedConditions.elementToBeClickable(productLink)).click();
    }
}

