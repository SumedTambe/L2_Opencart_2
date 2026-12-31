package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegisterPage;
import pageObjects.HomePage;
import testCasesBase.BaseTest;

public class TC001_AccountRegistrationTest extends BaseTest {

    @Test(groups = {"Master", "Sanity"})
    public void verify_account_registration() {

        logger.info("Started TC001_AccountRegistrationTest...");

        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickRegister();

            AccountRegisterPage arp = new AccountRegisterPage(driver);
            arp.setFirstName(randomName());
            arp.setLastName(randomName());
            arp.setEMail(randomEmail());
            arp.setTelephone(randomTelephoneNumber());

            String password = randomPassword();
            arp.setPassword(password);
            arp.setPasswordConfirm(password);

            arp.clickPrivacyPolicy();
            arp.clickContinue();

            String targetmsg = arp.getConfirmationMessage();

            if (targetmsg.equals("Your Account Has Been Created!")) {
                Assert.assertTrue(true);
            } else {
                Assert.assertTrue(false);
            }
        } catch (Exception e) {
            e.getMessage();
            Assert.fail();
        }

        logger.info("Finished TC001_AccountRegistrationTest...");
    }

}
