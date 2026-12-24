import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class Homework19 extends BaseTest{
    @Test
    public void deletePlaylist() {

        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        String playlistName = "Playlist " + System.currentTimeMillis();
        String expectedCreatedMessage = "Created playlist \"" + playlistName + ".\"";
        String expectedDeletedMessage = "Deleted playlist \"" + playlistName + ".\"";
        loginPage.logIn();

        homePage.plusButton();
        homePage.newPlaylistButton();
        homePage.setPlaylistName(playlistName);

        homePage.waitForNotification(expectedCreatedMessage);
        homePage.waitForNotificationToDisappear();

        homePage.choosePlayListFromSideBar(playlistName);
        homePage.deletePlaylistByXButton();


        homePage.waitForNotification(expectedDeletedMessage);

        Assert.assertEquals(homePage.getNotificationMsg(), expectedDeletedMessage
        );
    }


    }

