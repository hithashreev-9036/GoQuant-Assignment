package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage {

	WebDriver driver;

    @FindBy(id = "firstName") public WebElement firstName;
    @FindBy(id = "lastName") public WebElement lastName;

    @FindBy(id = "gender") public WebElement gender;
    @FindBy(id = "age") public WebElement age;
    @FindBy(id = "address") public WebElement address;
    @FindBy(id = "phone") public WebElement phone;

    @FindBy(id = "hobby") public WebElement hobbyDropdown;

    @FindBy(id = "currentPassword") public WebElement currentPassword;
    @FindBy(id = "newPassword") public WebElement newPassword;
    @FindBy(id = "newPasswordConfirmation") public WebElement confirmNewPassword;

    @FindBy(xpath = "//button[text()='Save']") public WebElement saveBtn;

    public ProfilePage(WebDriver d){
        this.driver = d;
        PageFactory.initElements(driver, this);
    }

    public void updateBasicInfo(String fn, String ln){
        firstName.clear();
        firstName.sendKeys(fn);
        lastName.clear();
        lastName.sendKeys(ln);
        saveBtn.click();
    }
}

