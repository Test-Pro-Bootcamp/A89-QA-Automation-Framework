import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class Homework19 extends BaseTest{
    @Test
    public void deletePlaylist(){
        LoginPage loginPage=new LoginPage(driver);
        HomePage homePage=new HomePage(driver);

        String expectedPlaylistDeletedMessage="Deleted playlist \"Playlist 19.\"";

        loginPage.logIn();
        homePage.choosePlayListFromSideBar("Playlist 19");
        homePage.deletePlaylistByXButton();

        Assert.assertEquals(homePage.getNotificationMsg(), expectedPlaylistDeletedMessage);
    }


    }

