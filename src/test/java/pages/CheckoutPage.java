package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;

public class CheckoutPage {
    WebDriver driver;
    WebDriverWait wait;
    By checkoutPageTitle =By.xpath("//div[@class='lefter']/h1[@class='codevz-section-title ']");
    By firstNameField = By.xpath("//input[@id='billing_first_name']");
    By lastNameField = By.xpath("//input[@id='billing_last_name']");
    By emailField = By.xpath("//input[@id='billing_email']");
    By phoneField = By.xpath("//input[@id='billing_phone']");
    By addressField = By.xpath("//input[@id='billing_address_1']");
    By cityField = By.xpath("//input[@id='billing_city']");
    By stateField = By.xpath("//span[@id='select2-billing_state-container']");
    By postcodeField = By.xpath("//input[@id='billing_postcode']");
    By placeOrderButton = By.xpath("//button[@data-value='Place order']");
    public CheckoutPage(WebDriver driver) {this.driver = driver;}
    @Step("driver waits for checkout page load")
    public void waitForCheckoutPageLoading() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutPageTitle));
    }
    public void fillCheckoutForm(String firstName, String lastName, String email, String phone, String address, String city, String state, String postcode) {
        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(firstName);

        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);

        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);

        driver.findElement(phoneField).clear();
        driver.findElement(phoneField).sendKeys(phone);

        driver.findElement(addressField).clear();
        driver.findElement(addressField).sendKeys(address);

        driver.findElement(cityField).clear();
        driver.findElement(cityField).sendKeys(city);

        driver.findElement(stateField).click();
        String[] options = {"Option 1", "Option 2", "Option 3", "Option 4"};
        JComboBox<String> comboBox = new JComboBox<>(options);
        JLabel label = new JLabel("Select an option 4 from the dropdown:");

        comboBox.addActionListener(e -> {
            String selectedOption = (String) comboBox.getSelectedItem();
            label.setText("Selected: " + selectedOption);
            JPanel panel = new JPanel();
            panel.add(comboBox);
            panel.add(label);
            JOptionPane.showMessageDialog(null, panel);
        });

        driver.findElement(postcodeField).clear();
        driver.findElement(postcodeField).sendKeys(postcode);

        driver.findElement(placeOrderButton).click();

    }
}
