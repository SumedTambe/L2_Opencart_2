package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

    //constructor
    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    //WebElements
    @FindBy(xpath = "//h2[normalize-space()='My Account']")
    WebElement msgHeading;
    @FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']") WebElement linkLogout;

    //Action Methods
    public boolean isMyAccountPageExist()
    {
        try {
            return msgHeading.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLogout()
    {
        linkLogout.click();
    }
}