import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class Homework21 extends BaseTest {

    @Test
    public void renamePlaylistContextClick() {

        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        String playlistName = "Playlist " + System.currentTimeMillis();
        String updatedPlaylistName = playlistName + " Updated";
        String expectedNotificationMsg = "Created playlist \"" + playlistName + ".\"";
        String expectedPlaylistUpdateNameMessage = "Updated playlist \"" + updatedPlaylistName + ".\"";

        loginPage.logIn();

        homePage.plusButton();
        homePage.newPlaylistButton();
        homePage.setPlaylistName(playlistName);

        homePage.waitForNotification(expectedNotificationMsg);

        Assert.assertEquals(homePage.getNotificationMsg(), expectedNotificationMsg);
        homePage.waitForNotificationToDisappear();

        homePage.contextClickPlayListFromSideBar(playlistName);
        homePage.clickEditButton();
        homePage.setPlaylistName(updatedPlaylistName);

        homePage.waitForNotification(expectedPlaylistUpdateNameMessage);
        Assert.assertEquals(homePage.getNotificationMsg(), expectedPlaylistUpdateNameMessage);

        homePage.deletePlaylist(updatedPlaylistName);

    }

    }

