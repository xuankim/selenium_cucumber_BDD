package utility;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.chrome.ChromeOptions;

public class Hooks {
    public static  BrowserDiver diver;

    public  static ChromeOptions options;

    @Before
    public void setUp() {
        diver = new BrowserDiver();
    }
    @After
    public void tearDown() {

        diver.close();
    }

}
