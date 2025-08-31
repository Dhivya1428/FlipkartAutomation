package FlipkartPages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {
    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    By homeLogo = By.xpath("//a[@href='/' and .//img[@alt='Flipkart']]");
  //  By accountMenu = By.xpath("//a[@title='Diiiii']");  
    By accountMenu = By.xpath("//div[text()='My Account']"); //div[text()='My Account']
    By logoutButton = By.xpath("//*[text()='Logout']");

    public LogoutPage() {
        this.driver = BasePage.driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    public void goToHomePage() {
        wait.until(ExpectedConditions.elementToBeClickable(homeLogo)).click();
    }

    public void printAllLinks() {
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Link Count are " + links.size());
        for (WebElement link : links) {
            System.out.println("Link of the flipkart page is : " + link.getText());
        }
    }

    public void logout() {
        WebElement account = wait.until(ExpectedConditions.visibilityOfElementLocated(accountMenu));
        actions.moveToElement(account).perform();

        WebElement logoutBtn = wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
        logoutBtn.click();
        System.out.println("Logged out successfully.");
    }
}
