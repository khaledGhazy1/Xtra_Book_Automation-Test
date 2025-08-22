package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

public class InventoryPage {
    WebDriver driver;
    WebDriverWait wait;

    By addToCart = By.xpath("//ul[@class='products columns-4']/li[@class='product type-product post-199 status-publish first instock product_cat-action product_cat-classic has-post-thumbnail shipping-taxable purchasable product-type-simple']/a[@data-product_id='199']");

    By CartButton = By.xpath("//div[@class='elms_shop_cart']/a[@href='https://xtratheme.com/elementor/book-shop/cart/']");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;this.wait= new WebDriverWait(driver, Duration.ofSeconds(10));}


    public void addToCart() {
//        wait.until(ExpectedConditions.visibilityOfElementLocated(addToCart)).click();
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(addToCart));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    @Step("Click on cart button to go to cart page")
    public void goToCart() {
        driver.findElement(CartButton).click();
    }

    }














