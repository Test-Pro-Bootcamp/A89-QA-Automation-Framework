import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class Homework20 extends BaseTest{
    @Test
    public void deletePlaylist(){
        LoginPage loginPage=new LoginPage(driver);
        HomePage homePage=new HomePage(driver);

        String expectedPlaylistDeletedMessage="Deleted playlist \"Playlist 20.\"";
        loginPage.logIn();
        homePage.choosePlayListFromSideBar("Playlist 20");
        homePage.deletePlaylistByXButton();

        Assert.assertEquals(homePage.getNotificationMsg(), expectedPlaylistDeletedMessage);
    }


}

