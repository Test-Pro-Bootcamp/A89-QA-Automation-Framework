import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class Homework21 extends BaseTest {
    @Test
    public void renamePlaylist(){
        LoginPage loginPage =new LoginPage(driver);
        HomePage homePage=new HomePage(driver);
        String expectedPlaylistUpdateNameMessage= "Updated playlist \"New Playlist Name.\"";

        loginPage.provideEmail("anastasiya.hutsalyuk@testpro.io");
        loginPage.providePassword("D5wS5XP1");
        loginPage.clickLogIn();
        homePage.doubleClickPlaylistFromSideBar("Homework-17");
        homePage.setPlaylistName("New Playlist Name");


        Assert.assertEquals(homePage.getNotificationMsg(), expectedPlaylistUpdateNameMessage);
    }
    }

