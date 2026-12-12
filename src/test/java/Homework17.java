import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class Homework17 extends BaseTest {
    @Test
    public void addSongToPlaylist()  {
        LoginPage loginPage=new LoginPage(driver);
        HomePage homePage=new HomePage(driver);

        String expectedNotificationMsg="Added 1 song into \"Add Song To Playlist.\"";

        loginPage.provideEmail("anastasiya.hutsalyuk@testpro.io");
        loginPage.providePassword("D5wS5XP1");
        loginPage.clickLogIn();
//        homePage.createANewPlaylist();
//        homePage.setPlaylistName("Add Song To Playlist");
        homePage.setSearchFiled("dark");
        homePage.clickVewAllButton();
        homePage.clickFirstSong();
        homePage.clickAddToButton();
        homePage.choosePlayListFromAddTo("Add Song To Playlist");

        Assert.assertEquals(homePage.getNotificationMsg(), expectedNotificationMsg);
    }
}
