package FlipkartPages;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetailPage {
    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    By addToCartButton = By.xpath("//button[@class = 'QqFHMw vslbG+ In9uk2']");
    By increaseQuantityButton = By.xpath("//button[text()='+']");
    By placeOrderButton = By.xpath("//button[@class='QqFHMw zA2EfJ _7Pd1Fp']");

    public ProductDetailPage() {
        this.driver = BasePage.driver;
        this.wait = BasePage.wait;
        this.actions = new Actions(driver);
    }

    public void switchToProductWindow() {
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(BasePage.currentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public void increaseQuantity(int times) throws InterruptedException {
        for (int i = 0; i < times; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(increaseQuantityButton)).click();
            Thread.sleep(2000);  
        }
    }

    public void placeOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
    }
}
