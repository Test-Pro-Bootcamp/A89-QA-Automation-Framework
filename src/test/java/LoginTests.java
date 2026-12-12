
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTests extends BaseTest {
    @Test
    public void loginValidEmailValidPassword() {
      LoginPage loginPage=new LoginPage(driver);
      HomePage homePage=new HomePage(driver);

      loginPage.provideEmail("anastasiya.hutsalyuk@testpro.io");
      loginPage.providePassword("D5wS5XP1");
      loginPage.clickLogIn();
      Assert.assertTrue(homePage.getUserAvatar(). isDisplayed());
    }

    @Test
    public void loginEmptyEmailEmptyPassword() {
        LoginPage loginPage=new LoginPage(driver);
        HomePage homePage=new HomePage(driver);

        loginPage.provideEmail(" ");
        loginPage.providePassword(" ");
        loginPage.clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());
    }

    @Test
    public void loginEmptyEmailValidPassword() {
        LoginPage loginPage=new LoginPage(driver);
        HomePage homePage=new HomePage(driver);

        loginPage.provideEmail(" ");
        loginPage.providePassword("D5wS5XP1");
        loginPage.clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());
    }

    @Test
    public void loginValidEmailEmptyPassword() {
        LoginPage loginPage=new LoginPage(driver);
        HomePage homePage=new HomePage(driver);

        loginPage.provideEmail("anastasiya.hutsalyuk@testpro.io");
        loginPage.providePassword(" ");
        loginPage.clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());
    }

    @Test
    public void loginValidEmailInvalidPassword() {
        LoginPage loginPage=new LoginPage(driver);
        HomePage homePage=new HomePage(driver);

        loginPage.provideEmail("anastasiya.hutsalyuk@testpro.io");
        loginPage.providePassword("dsgdrythtfyh ");
        loginPage.clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());
    }

    @Test
    public void loginInvalidEmailValidPassword() {
        LoginPage loginPage=new LoginPage(driver);
        HomePage homePage=new HomePage(driver);

        loginPage.provideEmail("anastasiya.hutsalyuk@test");
        loginPage.providePassword("D5wS5XP1");
        loginPage.clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());
    }

    @Test
    public void loginInvalidEmailInvalidPassword() {
        LoginPage loginPage=new LoginPage(driver);
        HomePage homePage=new HomePage(driver);

        loginPage.provideEmail("anastasiya.hutsalyuk@test");
        loginPage.providePassword("D5wS5XP1sdsds");
        loginPage.clickLogIn();

        Assert.assertTrue(loginPage.getLogInButton(). isDisplayed());

    }
}
