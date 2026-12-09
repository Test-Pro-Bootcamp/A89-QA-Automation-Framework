import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework19 extends BaseTest{
    @Test
    public void deletePlaylist() throws InterruptedException {
        String expectedPlaylistDeletedMessage="Deleted playlist \"Homework-19.\"";
        provideEmail();
        providePassword();
        clickLogIn();
        clickPlayList("Homework-19");
        clickDeleteButton();
        Assert.assertEquals(getDeletedPlaylistMessage(), expectedPlaylistDeletedMessage);
    }


    }

