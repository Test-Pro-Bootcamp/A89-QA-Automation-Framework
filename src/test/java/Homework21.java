import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework21 extends BaseTest {
    @Test
    public void renamePlaylist()throws InterruptedException {
        String expectedPlaylistUpdateNameMessage= "Updated playlist \"New Playlist Name.\"";
        provideEmail();
        providePassword();
        clickLogIn();
        contextClickPlayList("Homework-21");
        clickEditButton();
        renamePlaylistName("New Playlist Name");
        getUpdatePlaylistSuccessMsg();
        Assert.assertEquals(getUpdatePlaylistSuccessMsg(), expectedPlaylistUpdateNameMessage);
    }
    }

