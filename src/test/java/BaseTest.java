
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.net.MalformedURLException;
import java.net.URI;

public class BaseTest {

    protected WebDriver driver;
    protected String url;

    private static final String GRID_URL = "http://localhost:4444";

    public static WebDriver pickBrowser(String browser)
            throws MalformedURLException {

        switch (browser.toLowerCase()) {

            case "chrome":
                ChromeOptions gridChromeOptions = new ChromeOptions();

                return new RemoteWebDriver(
                        URI.create(GRID_URL).toURL(),
                        gridChromeOptions
                );

            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();

                return new RemoteWebDriver(
                        URI.create(GRID_URL).toURL(),
                        edgeOptions
                );

            default:
                WebDriverManager.chromedriver().setup();

                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--remote-allow-origins=*");

                return new ChromeDriver(chromeOptions);
        }
    }

    @BeforeMethod
    @Parameters({"BaseUrl", "browser"})
    public void launchBrowser(String baseURL, String browser)
            throws MalformedURLException {

        driver = pickBrowser(browser);

        driver.manage().window().maximize();

        url = baseURL;

        navigateToPage();
    }

    protected void navigateToPage() {
        driver.get(url);
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}