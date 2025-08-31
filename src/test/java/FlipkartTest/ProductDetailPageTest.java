package FlipkartTest;

import org.testng.annotations.Test;

import FlipkartPages.BasePage;
import FlipkartPages.ProductDetailPage;


public class ProductDetailPageTest extends BasePage {

    @Test(dependsOnMethods = "FlipkartTest.ProductSearchTest.searchProduct")
    public void productDetailActions() throws InterruptedException  {
        ProductDetailPage detailPage = new ProductDetailPage();

        detailPage.switchToProductWindow();
        detailPage.addToCart();
        detailPage.increaseQuantity(2);
        detailPage.placeOrder();
        System.out.println("Your place order is pending !... Enter your details to get your order product");
    }
}
       