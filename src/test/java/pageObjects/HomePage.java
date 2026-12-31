package pageObjects;

import org.apache.xmlbeans.impl.xb.xsdschema.FieldDocument;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

    //constructor
    public HomePage(WebDriver driver)
    {
        super(driver);
    }

    //WebElements
    @FindBy(xpath = "//span[normalize-space()='My Account']") WebElement linkMyAccount;
    @FindBy(xpath = "//a[normalize-space()='Register']") WebElement linkRegister;
    @FindBy(xpath = "(//a[normalize-space()='Login'])[1]") WebElement linkLogin;

    //Action Methods
    public void clickMyAccount()
    {
        linkMyAccount.click();
    }
    public void clickRegister() { linkRegister.click();}
    public void clickLogin(){ linkLogin.click();}

}
