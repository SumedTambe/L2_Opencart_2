package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testCasesBase.BaseTest;

public class TC002_LoginTest extends BaseTest {

    @Test(groups = {"Master", "Regression"})
    public void veriy_login()
    {
        logger.info("Started TC002_LoginTest...");

        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            LoginPage lp = new LoginPage(driver);
            lp.setEMailAddress(p.getProperty("eMailAddress"));
            lp.setPassword(p.getProperty("password"));
            lp.clickLogin();

            MyAccountPage map = new MyAccountPage(driver);
            boolean targetpage = map.isMyAccountPageExist();

            Assert.assertEquals(targetpage, true, "Login Failed.");

        } catch (Exception e) {
            Assert.fail();
        }

        logger.info("Finished TC002_LoginTest...");
    }

}
