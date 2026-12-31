package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegisterPage extends BasePage {

    //Constructor
    public AccountRegisterPage(WebDriver driver)
    {
        super(driver);
    }

    //WebElements
    @FindBy(xpath = "(//input[@id='input-firstname'])[1]") WebElement txtFirstName;
    @FindBy(xpath = "//input[@id='input-lastname']") WebElement txtLastName;
    @FindBy(xpath = "//input[@id='input-email']") WebElement txtEMail;
    @FindBy(xpath = "//input[@id='input-telephone']") WebElement txtTelephone;
    @FindBy(xpath = "//input[@id='input-password']") WebElement txtPassword;
    @FindBy(xpath = "//input[@id='input-confirm']") WebElement txtPasswordConfirm;
    @FindBy(xpath = "//input[@name='agree']") WebElement chkbPrivacyPolicy;
    @FindBy(xpath = "//input[@value='Continue']") WebElement btnContinue;
    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgConfirmation;

    //Action Methods
    public void setFirstName(String firstName)
    {
        txtFirstName.sendKeys(firstName);
    }

    public void setLastName(String lastName)
    {
        txtLastName.sendKeys(lastName);
    }

    public void setEMail(String email)
    {
        txtEMail.sendKeys(email);
    }

    public void setTelephone(String telephone)
    {
        txtTelephone.sendKeys(telephone);
    }

    public void setPassword(String password)
    {
        txtPassword.sendKeys(password);
    }

    public void setPasswordConfirm(String passwordConfirm)
    {
        txtPasswordConfirm.sendKeys(passwordConfirm);
    }

    public void clickPrivacyPolicy()
    {
        chkbPrivacyPolicy.click();
    }

    public void clickContinue()
    {
        btnContinue.click();
    }

    public String getConfirmationMessage()
    {
        try {
            return msgConfirmation.getText();
        }
        catch (Exception e){
            return e.getMessage();
        }
    }
}
