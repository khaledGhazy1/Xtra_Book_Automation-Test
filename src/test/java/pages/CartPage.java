package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;
    By checkoutButton = By.xpath("//div[@class='wc-proceed-to-checkout']/a[@class='checkout-button button alt']");
    By CartButton = By.xpath("//div[@class='elms_shop_cart']/a[@href='https://xtratheme.com/elementor/book-shop/cart/']");
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void clickCheckoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }
    @Step("diver waits for cart page to load")

    public void waitForCartPageLoading(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(CartButton));

}}

