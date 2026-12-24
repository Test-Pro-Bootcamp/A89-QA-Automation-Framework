
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class CreatePlaylistTests extends BaseTest {

    @Test
    public void createANewPlayList() {

        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = loginPage.logIn();

        String playlistName = "Playlist " + System.currentTimeMillis();

        String expectedNotificationMsg = "Created playlist \"" + playlistName + ".\"";

        homePage.plusButton()
                .newPlaylistButton()
                .setPlaylistName(playlistName);


        homePage.waitForNotification(expectedNotificationMsg);

        Assert.assertEquals(homePage.getNotificationMsg(), expectedNotificationMsg);

        homePage.deletePlaylist(playlistName);
    }
}