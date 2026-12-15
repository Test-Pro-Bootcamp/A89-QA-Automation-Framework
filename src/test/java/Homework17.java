import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class Homework17 extends BaseTest {
    @Test
    public void addSongToPlaylist()  {
        LoginPage loginPage=new LoginPage(driver);
        HomePage homePage=new HomePage(driver);
        String expectedNotificationMsg="Added 1 song into \"newPlaylistName.\"";
        loginPage.logIn();
//        homePage.createANewPlaylist();
//        homePage.setPlaylistName("newPlaylistName");
        homePage.setSearchFiled("dark");
        homePage.clickViewAllButton();
        homePage.clickFirstSong();
        homePage.clickAddToButton();
        homePage.choosePlayListFromAddTo("newPlaylistName");

        Assert.assertEquals(homePage.getNotificationMsg(), expectedNotificationMsg);
    }


    @Test
    public void createANewPlayList(){
        LoginPage loginPage=new LoginPage(driver);
        HomePage homePage=new HomePage(driver);

        loginPage.logIn();
        homePage.plusButton();
        homePage.newPlaylistButton();
        homePage.setPlaylistName("newPlaylistName");


    }
}
