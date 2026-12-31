package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testCasesBase.BaseTest;
import utilities.DataProviders;

public class TC003_LoginDataDrivenTest extends BaseTest {

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = {"Master", "DDT"})
    public void verify_loginDDT(String email, String pwd, String exp)
    {
        logger.info("Started TC003_LoginDataDrivenTest...");

        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            LoginPage lp = new LoginPage(driver);
            lp.setEMailAddress(email);
            lp.setPassword(pwd);
            lp.clickLogin();

            MyAccountPage map = new MyAccountPage(driver);
            boolean targetPage = map.isMyAccountPageExist();

            if (exp.equalsIgnoreCase("Valid")) {
                if (targetPage == true) {
                    Assert.assertTrue(true);
                    map.clickLogout();
                } else {
                    Assert.assertTrue(false);
                }
            }

            if (exp.equalsIgnoreCase("Invalid")) {
                if (targetPage == true) {
                    map.clickLogout();
                    Assert.assertTrue(false);
                } else {
                    Assert.assertTrue(true);
                }
            }
        } catch (Exception e) {
            Assert.fail();
        }

        logger.info("Finished TC003_LoginDataDrivenTest...");
    }
}
