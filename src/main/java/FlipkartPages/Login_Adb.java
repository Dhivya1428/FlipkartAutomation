package FlipkartPages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Login_Adb {
    WebDriver driver;
    WebDriverWait wait;

    public Login_Adb() {
        this.driver = BasePage.driver;
        this.wait = BasePage.wait;
    }

    By loginButton = By.xpath("//a[contains(text(),'Login')]");
    By mobileNumberField = By.xpath("//input[@class='r4vIwl BV+Dqf']");
    By requestOtpButton = By.xpath("//button[@class='QqFHMw twnTnD _7Pd1Fp']");
    By otpField = By.xpath("//input[@type='text' and @maxlength='1']");
    By verifyButton = By.xpath("//button[contains(text(),'Verify')]");


    public static String getOTP() {
        String otp = null;
        try {
            ProcessBuilder builder = new ProcessBuilder(
                "adb", "shell", "content", "query",
                "--uri", "content://sms/inbox",
                "--projection", "body",
                "--sort", "date"
            );
            builder.redirectErrorStream(true);
            Process process = builder.start();

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            StringBuilder smsBody = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                smsBody.append(line).append("\n");
            }
            reader.close();

            Matcher matcher = Pattern.compile("\\b\\d{6}\\b").matcher(smsBody.toString());
            while (matcher.find()) {
                otp = matcher.group(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return otp;
    }

    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public void enterMobileNumber(String mobile) throws InterruptedException {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(mobileNumberField));
        input.clear();
        input.sendKeys(mobile);
    }

    public void clickRequestOtp() {
        wait.until(ExpectedConditions.elementToBeClickable(requestOtpButton)).click();
    }

    public void enterOTP(String otp) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(otpField));
        input.clear();
        input.sendKeys(otp);
    }

    public void clickVerify() {
        wait.until(ExpectedConditions.elementToBeClickable(verifyButton)).click();
    }
}
