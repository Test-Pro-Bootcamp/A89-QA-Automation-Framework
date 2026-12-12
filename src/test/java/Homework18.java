
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class Homework18 extends BaseTest{


 @Test
 public void playSong()  {
     LoginPage loginPage=new LoginPage(driver);
     HomePage homePage=new HomePage(driver);

     loginPage.provideEmail("anastasiya.hutsalyuk@testpro.io");
     loginPage.providePassword("D5wS5XP1");
     loginPage.clickLogIn();
     homePage.clickNextSongButton();
     homePage.clickPlayResumeButton();

Assert.assertTrue(homePage.isSongPlaying().isDisplayed());

 }



 }

