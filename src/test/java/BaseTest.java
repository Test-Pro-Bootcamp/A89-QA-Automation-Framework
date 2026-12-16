import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import javax.swing.*;


public class BaseTest {
public   WebDriver driver=null;
public  String url=null;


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