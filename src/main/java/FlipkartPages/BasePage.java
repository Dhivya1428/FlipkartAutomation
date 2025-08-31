package FlipkartPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class BasePage {

    public static WebDriver driver;
    public static WebDriverWait wait;
    public static String currentWindow;
  
    public static void initializeBrowser() {
    	WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        currentWindow = driver.getWindowHandle();
    }

    public static void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
