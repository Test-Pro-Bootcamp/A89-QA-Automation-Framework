
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.TestData;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver givenDriver) {
        super(givenDriver);
    }

    @FindBy(css = "[type='email']")
    private WebElement emailField;

    @FindBy(css = "[type='password']")
    private WebElement passwordField;

    @FindBy(css = "[type='submit']")
    private WebElement logInButton;

    @FindBy(css = "[href='registration']")
    private WebElement registrationLink;


    public LoginPage provideEmail(String email) {
        findElement(emailField).clear();
        findElement(emailField).sendKeys(email);
        return this;
    }

    public LoginPage providePassword(String password) {
        findElement(passwordField).clear();
        findElement(passwordField).sendKeys(password);
        return this;
    }

    public HomePage clickLogIn() {
        click(logInButton);
        return new HomePage(driver);
    }

    public HomePage logIn() {
        provideEmail(TestData.EMAIL);
        providePassword(TestData.PASSWORD);
        return clickLogIn();
    }

    public HomePage logInTest(String email, String password) {
        provideEmail(email);
        providePassword(password);
        return clickLogIn();
    }

    public WebElement getLogInButton() {
        return findElement(logInButton);
    }

    public void clickRegistrationButton() {
        click(registrationLink);
    }
}