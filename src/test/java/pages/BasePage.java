package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;

    public BasePage(WebDriver givenDriver) {
        driver = givenDriver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);

        PageFactory.initElements(driver, this);
    }


    protected WebElement findElement(WebElement webElement) {
        return wait.until(
                ExpectedConditions.visibilityOf(webElement)
        );
    }


    protected WebElement findElementByXpath(String xpath) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))
        );
    }


    protected void click(WebElement webElement) {
        wait.until(
                ExpectedConditions.elementToBeClickable(webElement)
        ).click();
    }


    protected void hover(WebElement webElement) {
        actions.moveToElement(findElement(webElement)).perform();
    }


    protected void doubleClick(WebElement webElement) {
        actions.moveToElement(findElement(webElement))
                .doubleClick()
                .perform();
    }


    protected void contextClick(WebElement webElement) {
        actions.moveToElement(findElement(webElement))
                .contextClick()
                .perform();
    }


    protected void waitForNotificationToDisappear(WebElement notification) {
        wait.until(
                ExpectedConditions.invisibilityOf(notification)
        );
    }

    @FindBy(css = "div.success.show")
    private WebElement notificationMsg;


    public String getNotificationMsg() {
        return findElement(notificationMsg).getText();
    }


    public void waitForNotification(String expectedMessage) {
        wait.until(
                ExpectedConditions.visibilityOf(notificationMsg)
        );

    }

    public void waitForNotificationToDisappear() {
        waitForNotificationToDisappear(notificationMsg);
    }
}