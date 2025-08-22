package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static javax.swing.text.html.CSS.getAttribute;

public class loginPage {
    WebDriver driver;
    WebDriverWait wait;
    By LoginButton1=By.xpath("//div[@class='cz_elm button_header_2_right_2 inner_button_header_2_right_0']/a[@href='#cz_login_popup']");
    By usernameField = By.xpath("//form[@id='cz_l']/input[@name='username']");
    By passwordField = By.xpath("//form[@id='cz_l']/input[@name='password']");
    By security_login=By.xpath("//form[@id='cz_l']/input[@name='security_login']");
    By loginButton = By.xpath("//form[@id='cz_l']/input[@value='Login now']");
public  loginPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
    }

    public void login(String username, String password) {
    driver.findElement(LoginButton1).click();
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(security_login).click();
//        String captchaPlaceholder = driver.findElement(security_login)
//                .getAttribute("placeholder");
//
//        Pattern pattern = Pattern.compile("\\d+");
//        Matcher matcher = pattern.matcher(captchaPlaceholder);
//        int sum = 0;
//        while (matcher.find()) {
//            sum += Integer.parseInt(matcher.group());
//        }
//
//        driver.findElement(security_login_a)
//                .sendKeys(String.valueOf(sum));
//
//        driver.findElement(security_login_a).click();
        String placeholderText = driver.findElement(security_login).getAttribute("placeholder");

        String[] parts = placeholderText.replaceAll("[^0-9]+", " ").trim().split(" ");
        int num1 = Integer.parseInt(parts[0]);
        int num2 = Integer.parseInt(parts[1]);
        int sum = num1 + num2;
        driver.findElement(security_login).sendKeys(String.valueOf(sum));
        driver.findElement(loginButton).click();
    }




}
