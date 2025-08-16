package pages;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utility.BrowserDiver;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class LoginPage  {
    private WebDriver driver;
    public LoginPage() {
        driver = BrowserDiver.getDriver();  // dùng shared driver
    }

    public void navigateToLoginPages() {
        driver.get("http://localhost:5173/login");
    }
    public static String emailxpath = "//input[@type='email']";
    public static String passwordxpath = "//input[@type='password']";
    public static String loginButton = "//button[@type='submit']";



    public void senkeys_email(String email){
        driver.findElement(By.xpath(emailxpath)).sendKeys(email);
    }
    public  void senkeys_password(String password){
        driver.findElement(By.xpath(passwordxpath)).sendKeys(password);
    }
    public void loginButton(){
        driver.findElement(By.xpath(loginButton)).click();
    }

    public void verifyAfterLogin(String message) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try{
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            String alertText = alert.getText();
            assertEquals("Sai thông báo lỗi!", message, alertText);
            alert.accept();
        }
        catch (TimeoutException ex) {
            String actualTitle = driver.findElement(By.className("text-3xl")).getText();
            assertEquals("Lỗi!!!!",message, actualTitle);

        }
    }



}
