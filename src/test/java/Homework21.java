import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class Homework21 extends BaseTest {
//   @Test
//    public void renamePlaylistDoubleClick(){
//        LoginPage loginPage =new LoginPage(driver);
//        HomePage homePage=new HomePage(driver);
//        String expectedPlaylistUpdateNameMessage= "Updated playlist \"New Playlist Name.\"";
//
//        loginPage.logIn();
//        homePage.doubleClickPlaylistFromSideBar("homework");
//        homePage.setPlaylistName("New Playlist Name");
//        Assert.assertEquals(homePage.getNotificationMsg(), expectedPlaylistUpdateNameMessage);
//
//    }
    @Test
    public void renamePlaylistContextClick(){
        LoginPage loginPage =new LoginPage(driver);
        HomePage homePage=new HomePage(driver);
        String expectedPlaylistUpdateNameMessage= "Updated playlist \"New Playlist Name.\"";

        loginPage.logIn();
        homePage.contextClickPlayListFromSideBar("Add Song To Playlist");
        homePage.clickEditButton();
        homePage.setPlaylistName("New Playlist Name");
        Assert.assertEquals(homePage.getNotificationMsg(), expectedPlaylistUpdateNameMessage);




    }

    }

