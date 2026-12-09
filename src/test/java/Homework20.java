import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework20  extends BaseTest{
        @Test
        public void deletePlaylist() throws InterruptedException {
            String expectedPlaylistDeletedMessage="Deleted playlist \"Homework-20.\"";
            provideEmail();
            providePassword();
            clickLogIn();
            clickPlayList("Homework-20");
            clickDeleteButton();
            Assert.assertEquals(getDeletedPlaylistMessage(), expectedPlaylistDeletedMessage);
        }


    }


