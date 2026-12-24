
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTests extends BaseTest {
    @Test
    public void loginValidEmailValidPassword() {
      LoginPage loginPage=new LoginPage(driver);
      HomePage homePage=new HomePage(driver);

      loginPage.provideEmail("anastasiya.hutsalyuk@testpro.io")
              .providePassword("D5wS5XP1")
              .clickLogIn();

      Assert.assertTrue(homePage.getUserAvatar(). isDisplayed());
    }

    @Test
    public void loginEmptyEmailEmptyPassword() {
        String baseURL="https://qa.koel.app/";
        LoginPage loginPage=new LoginPage(driver);

        loginPage.provideEmail("")
                .providePassword("")
                .clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), baseURL);
    }

    @Test
    public void loginEmptyEmailValidPassword() {
        String baseURL="https://qa.koel.app/";
        LoginPage loginPage=new LoginPage(driver);


        loginPage.provideEmail("")
                .providePassword("D5wS5XP1")
                .clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), baseURL);
    }

    @Test
    public void loginValidEmailEmptyPassword() {
        String baseURL="https://qa.koel.app/";
        LoginPage loginPage=new LoginPage(driver);

        loginPage.provideEmail("anastasiya.hutsalyuk@testpro.io")
                .providePassword("")
                .clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), baseURL);
    }

    @Test
    public void loginValidEmailInvalidPassword() {
        String baseURL="https://qa.koel.app/";
        LoginPage loginPage=new LoginPage(driver);

        loginPage.provideEmail("anastasiya.hutsalyuk@testpro.io")
                .providePassword("dsgdrythtfyh ")
                .clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), baseURL);
    }

    @Test
    public void loginInvalidEmailValidPassword() {
        String baseURL="https://qa.koel.app/";
        LoginPage loginPage=new LoginPage(driver);

        loginPage.provideEmail("anastasiya.hutsalyuk@test")
                .providePassword("D5wS5XP1")
                .clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), baseURL);
    }

    @Test
    public void loginInvalidEmailInvalidPassword() {
        String baseURL="https://qa.koel.app/";
        LoginPage loginPage=new LoginPage(driver);

        loginPage.provideEmail("anastasiya.hutsalyuk@test")
                .providePassword("D5wS5XP1sdsds")
                .clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), baseURL);

    }
}
