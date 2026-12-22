import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BasePage;
import pages.HomePage;
import pages.LoginPage;

public class Homework21 extends BaseTest {
   @Test
    public void renamePlaylistDoubleClick(){
        LoginPage loginPage =new LoginPage(driver);
        HomePage homePage=new HomePage(driver);
       String expectedNotificationMsg="Created playlist \"New Playlist.\"";
       String expectedPlaylistUpdateNameMessage= "Updated playlist \"New Playlist Name.\"";

       loginPage.logIn();
       homePage.plusButton();
       homePage.newPlaylistButton();
       homePage.setPlaylistName("New Playlist");
       Assert.assertEquals(homePage.getNotificationMsg(), expectedNotificationMsg);

       homePage.waitForNotificationToDisappear();

        homePage.doubleClickPlaylistFromSideBar("New Playlist");
        homePage.setPlaylistName("New Playlist Name");
        Assert.assertEquals(homePage.getNotificationMsg(), expectedPlaylistUpdateNameMessage);

    }
    @Test
    public void renamePlaylistContextClick(){
        LoginPage loginPage =new LoginPage(driver);
        HomePage homePage=new HomePage(driver);
        BasePage basePage=new BasePage(driver);

        String expectedNotificationMsg="Created playlist \"New Playlist.\"";
        String expectedPlaylistUpdateNameMessage= "Updated playlist \"New Playlist Name.\"";

        loginPage.logIn();
        homePage.plusButton();
        homePage.newPlaylistButton();
        homePage.setPlaylistName("New Playlist");
        Assert.assertEquals(homePage.getNotificationMsg(), expectedNotificationMsg);

        homePage.waitForNotificationToDisappear();

        homePage.contextClickPlayListFromSideBar("New Playlist");
        homePage.clickEditButton();
        homePage.setPlaylistName("New Playlist Name");
        Assert.assertEquals(homePage.getNotificationMsg(), expectedPlaylistUpdateNameMessage);




    }

    }

