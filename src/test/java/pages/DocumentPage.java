package pages;

import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utility.BrowserDiver;

import java.time.Duration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class DocumentPage {
    private WebDriver driver;
    public DocumentPage() {
        this.driver = BrowserDiver.getDriver();  // dùng shared driver
    }

    public static String documentxpath = "//a[@href='/documents']";
    public static String contentDocumentFoldersxpath= "//h2[text()='Folders']";
    public static String contentDocumentNotesxpath= "//h2[text()='Notes']";
    public static String newNoteInput= "//input[@placeholder='+ New note']";


    public void ClickDocumenttab(){
        driver.findElement(By.xpath(documentxpath)).click();
    }

    public void VerifyContentDocumentPage(){
        boolean foldersexists = driver.findElements(By.xpath(contentDocumentFoldersxpath)).size()>0;
        boolean notesexists = driver.findElements(By.xpath(contentDocumentNotesxpath)).size()>0;

        assertTrue("❌ 'Folders' không tồn tại", foldersexists);
        assertTrue("❌ 'Notes' không tồn tại", notesexists);
    }

    public String newnote;

    public static String generateUniqueNote() {
        return "newnote " + System.currentTimeMillis();
    }

    public void inputNewnote(){
        System.out.println(newnote);
        newnote = generateUniqueNote() ;
        System.out.println(newnote);
        driver.findElement(By.xpath(newNoteInput)).sendKeys(newnote);
    }

    public void pressEnter(){
        driver.findElement(By.xpath(newNoteInput)).sendKeys(Keys.ENTER);
    }

    public static String nameinListNoteXpath = "//ul[@class='pt-4 overflow-y-auto flex-1']/li[1]";
    public void verifyListNote(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement firstNote = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(nameinListNoteXpath)));
        String listNote = driver.findElement(By.xpath(nameinListNoteXpath)).getText();
        Assert.assertEquals("Li đầu tiên không đúng",newnote, listNote);

    }
}
