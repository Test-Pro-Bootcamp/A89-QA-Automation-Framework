import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import javax.swing.*;
import java.time.Duration;

public class BaseTest {
public static  WebDriver driver=null;
public static String url=null;
public static WebDriverWait wait=null;
public  static Actions actions=null;

@BeforeSuite
    static void setupClass() {
        WebDriverManager.chromedriver().setup();
}

    @BeforeMethod
    @Parameters({"BaseUrl"})
    public void launchBrowser(String baseURL){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver=new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        url=baseURL;
        navigateToPage();
    }


    public void navigateToPage(){
        driver.get(url);
}


    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }


}