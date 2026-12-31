package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    //constructor
    public LoginPage(WebDriver driver)
    {
        super(driver);
    }

    //WebElements
    @FindBy(xpath = "//input[@id='input-email']") WebElement txtEMailAddress;
    @FindBy(xpath = "//input[@id='input-password']") WebElement txtPassword;
    @FindBy(xpath = "//input[@value='Login']") WebElement btnLogin;

    //Action Methods
    public void setEMailAddress(String eMailAddress)
    {
        txtEMailAddress.sendKeys(eMailAddress);
    }

    public void setPassword(String password)
    {
        txtPassword.sendKeys(password);
    }

    public void clickLogin()
    {
        btnLogin.click();
    }

}
