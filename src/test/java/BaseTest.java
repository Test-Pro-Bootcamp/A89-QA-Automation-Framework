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
public WebDriver driver=null;
public String url;
public WebDriverWait wait;
public  Actions actions=null;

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

    public void provideEmail(){
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[type='email']")));
        emailField.clear();
        emailField.sendKeys("anastasiya.hutsalyuk@testpro.io");
}
    public void providePassword(){
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[type='password']")));
        emailField.clear();
        emailField.sendKeys("D5wS5XP1");
    }
    public void clickLogIn(){
        WebElement logInButton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[type='submit']")));
        logInButton.click();
    }
    public void searchSong(String name) throws InterruptedException {
        WebElement searchField= wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[type='search']")));
        searchField.clear();
        searchField.sendKeys(name);

    }
    public void clickViewAll() throws InterruptedException {
        WebElement viewAllButton= wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='view-all-songs-btn']")));
        viewAllButton.click();

    }
    public void clickFirstSong() throws InterruptedException {
        WebElement firstSong=  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[@id='songResultsWrapper'] //tr[@class='song-item'][1]")));
        firstSong.click();

    }
    public void clickAddTo() throws InterruptedException {
        WebElement addToButton=  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[title='Add selected songs to…']")));
        addToButton.click();

    }
    public void choosePlayList(String playlistName) {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'" + playlistName + "')]")));

    }
    public void contextClickPlayList(String playlistName){
    WebElement choosePlaylistByName=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'" + playlistName + "')]")));
actions.contextClick(choosePlaylistByName).perform();
    }
    public void clickEditButton(){
    WebElement editButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='playlists']//nav/ul/li[1]")));
        editButton.click();
    }
    public void renamePlaylistName(String newPlaylistName){
        WebElement playListInputField =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-testid='inline-playlist-name-input']")));
        playListInputField.sendKeys(Keys.chord(Keys.CONTROL,"A", Keys.BACK_SPACE));
        playListInputField.sendKeys(newPlaylistName);
        playListInputField.sendKeys(Keys.ENTER);
    }
    public String getUpdatePlaylistSuccessMsg(){
        WebElement notification= wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.success.show")));
        return notification.getText();
    }
public String getAddToPlaylistSuccessMsg(){
        WebElement notification= wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.success.show")));
        return notification.getText();
}
public void clickPlayList(String name) {
        WebElement clickPlayList = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//section[@id='playlists']//a[contains(normalize-space(.), '" + name + "')]")));
        clickPlayList.click();
    }
    public void clickDeleteButton() {
        WebElement deleteButton =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[title='Delete this playlist']")));
        deleteButton.click();
    }
    public String getDeletedPlaylistMessage(){
        WebElement notification =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.success.show")));
        return notification.getText();
    }
    public void clickPlay(){
        WebElement playNextSongButton= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@data-testid='play-next-btn']")));
        WebElement playButton=  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-testid='play-btn']")));
        playNextSongButton.click();
        playButton.click();
    }

    public boolean isSongPlaying(){
        WebElement soundBar= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-testid='sound-bar-play']")));
        return soundBar.isDisplayed();
    }


    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }


}