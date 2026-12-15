package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver givenDriver){
        super(givenDriver);
    }

    By emailField=By.cssSelector("[type='email']");
    By passwordField=By.cssSelector("[type='password']");
    By logInButton=By.cssSelector("[type='submit']");
    By registrationLink=By.cssSelector("[href='registration']");

public void provideEmail(String email){
    findElement(emailField).clear();
    findElement(emailField).sendKeys(email);
}
public void providePassword(String password) {
    findElement(passwordField).clear();
        findElement(passwordField).sendKeys(password);
}
public void clickLogIn() {
        findElement(logInButton).click();
}

public void logIn(){
    provideEmail("anastasiya.hutsalyuk@testpro.io");
    providePassword("D5wS5XP1");
    clickLogIn();
}

public WebElement getLogInButton(){
    return findElement(logInButton);

}
public void clickRegistrationButton(){
    findElement(registrationLink).click();
}

}
