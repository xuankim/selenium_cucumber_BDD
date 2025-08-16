package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utility.BrowserDiver;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class HomePage {
    private WebDriver driver;
    public HomePage() {
        this.driver = BrowserDiver.getDriver();  // dùng shared driver
    }

    public void verifyTitle() {
        String expectedTitle = "Hello world!";
        String actualTitle = driver.findElement(By.className("text-3xl")).getText();
        System.out.println("Page title " + actualTitle);
        assertEquals(expectedTitle, actualTitle);
    }

}
