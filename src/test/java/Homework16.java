import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class Homework16 extends BaseTest {

    @Test
    public void registrationNavigation() {

        LoginPage loginPage = new LoginPage(driver);

        String registrationUrl = "https://qa.koel.app/registration";

        loginPage.clickRegistrationButton();


        Assert.assertEquals(driver.getCurrentUrl(), registrationUrl);
    }

}