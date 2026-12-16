import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

    public class CreatePlaylistTests extends BaseTest {
        @Test
        public void createANewPlayList(){
            LoginPage loginPage=new LoginPage(driver);
            HomePage homePage=new HomePage(driver);
            String expectedNotificationMsg="Created playlist \"newPlaylistName.\"";

            loginPage.logIn();

            homePage.plusButton();
            homePage.newPlaylistButton();
            homePage.setPlaylistName("newPlaylistName");
            Assert.assertEquals(homePage.getNotificationMsg(), expectedNotificationMsg);

        }
}
