package Test;

import Base.BaseTest;
import io.qameta.allure.*;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.loginPage;
@Listeners({AllureTestNg.class,})
@Epic("Book Shop Automation")
@Feature("E2E Purchase Flow")

 public class E2ETest extends BaseTest {
    @Test(description="User can log in ,add product to cart , checkout and complete order")
    @Story(" User completes a full successful purchase flow")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test full user flow:login -> add to cart->order owerview->finish order")
    public void flowPurchaseTest() {

        loginPage loginPage1 = new loginPage(driver);
        InventoryPage inventoryPage1 = new InventoryPage(driver);
        CartPage cartPage1 = new CartPage(driver);
        CheckoutPage checkoutPage1 = new CheckoutPage(driver);
        loginPage1.login("tomsmith", "12345678");
        inventoryPage1.addToCart();
        inventoryPage1.goToCart();
        cartPage1.waitForCartPageLoading();
        cartPage1.clickCheckoutButton();
        checkoutPage1.waitForCheckoutPageLoading();
        checkoutPage1.fillCheckoutForm("tom", "smith", "tomsmith20@gmail.com", "01067866045", "123 Main St", "California", "Cairo", "5555 3412 4444 1115");
        checkoutPage1.waitForCheckoutPageLoading();




    }
}