import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework18 extends BaseTest{
 @Test
 public void playSong()  {
//     navigateToPage();
     provideEmail();
     providePassword();
     clickLogIn();
     clickPlay();
     Assert.assertTrue(isSongPlaying());
 }



 }

