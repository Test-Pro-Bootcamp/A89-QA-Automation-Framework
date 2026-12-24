import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class Homework17 extends BaseTest {
    @Test
    public void addSongToPlaylist() {

        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        String playlistName = "Playlist " + System.currentTimeMillis();
        String expectedCreatedMessage = "Created playlist \"" + playlistName + ".\"";
        String expectedAddedMessage = "Added 1 song into \"" + playlistName + ".\"";

        loginPage.logIn();

        homePage.plusButton();
        homePage.newPlaylistButton();
        homePage.setPlaylistName(playlistName);

        Assert.assertEquals(homePage.getNotificationMsg(), expectedCreatedMessage);
        homePage.waitForNotificationToDisappear();

        homePage.clickHomePageButton();
        homePage.setSearchField("dark");
        homePage.clickViewAllButton();
        homePage.clickFirstSong();


        homePage.clickAddToButton();
        homePage.choosePlayListFromAddTo(playlistName);


        homePage.waitForNotification(expectedAddedMessage);

        Assert.assertEquals(homePage.getNotificationMsg(), expectedAddedMessage);

    }

}
