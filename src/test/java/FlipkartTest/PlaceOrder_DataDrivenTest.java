package FlipkartTest;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

//import FlipkartTest.BaseTest;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import FlipkartPages.BasePage;
import FlipkartPages.PlaceOrder_DataDrivenPage;


public class PlaceOrder_DataDrivenTest extends BasePage {

    @DataProvider(name = "CustomerDetails")
    public Object[][] getCustomerData() throws IOException, BiffException {
        FileInputStream file = new FileInputStream("C:\\Users\\DHIVYA\\Documents\\Custom Office Templates\\Flipkart.xls");
        Workbook workbook = Workbook.getWorkbook(file);
        Sheet sheet = workbook.getSheet(0);

        int rows = sheet.getRows();
        int cols = sheet.getColumns();
        Object[][] data = new Object[rows - 1][cols];

        for (int i = 1; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = sheet.getCell(j, i).getContents();
            }
        }
        workbook.close();
        return data;
    }

    @Test(dataProvider = "CustomerDetails", dependsOnMethods = "FlipkartTest.ProductDetailPageTest.productDetailActions")
    public void enterCustomerDetails(String name, String phone, String pincode, String locality,
                                     String address, String landmark, String alterPhone) throws InterruptedException {
        PlaceOrder_DataDrivenPage placeOrderPage = new PlaceOrder_DataDrivenPage();

        placeOrderPage.enterCustomerDetails(name, phone, pincode, locality, address, landmark, alterPhone);
        placeOrderPage.scrollDown();
        placeOrderPage.clickSave();

        System.out.println("My Details :");
        System.out.println("Name :" + name);
        System.out.println("Phone Number :" + phone);
        System.out.println("Pincode :" + pincode);
        System.out.println("Locality :" + locality);
        System.out.println("Address :" + address);
        System.out.println("Landmark :" + landmark);
        System.out.println("Alternate Number :" + alterPhone);

        Thread.sleep(2000); 
        placeOrderPage.enterEmail("gdhivya351@gmail.com");
        placeOrderPage.clickContinue();
        placeOrderPage.agreeTerms();
        
        Thread.sleep(5000);
        TakesScreenshot screenshot = (TakesScreenshot)BaseTest.driver;
   	    File Type = screenshot.getScreenshotAs(OutputType.FILE);
   	    File Path = new File("C:\\Users\\DHIVYA\\OneDrive\\Pictures\\PaymentSCreenShot.jpg");
   	    try {
            FileHandler.copy(Type, Path);
            System.out.println("Screenshot saved");
        } catch (IOException e) {
            System.out.println("Screenshot failed " + e.getMessage());
        }

        Thread.sleep(3000); 
        BasePage.driver.navigate().back();
    }
}
