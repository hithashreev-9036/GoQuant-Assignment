package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {

	WebDriver driver;

    @FindBy(id="username") WebElement loginName;
    @FindBy(id="firstName") WebElement firstName;
    @FindBy(id="lastName") WebElement lastName;
    @FindBy(id="password") WebElement password;
    @FindBy(id="confirmPassword") WebElement confirmPassword;
    @FindBy(className="btn-default") WebElement registerBtn;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void register(String user, String fn, String ln, String pwd) {
        loginName.sendKeys(user);
        firstName.sendKeys(fn);
        lastName.sendKeys(ln);
        password.sendKeys(pwd);
        confirmPassword.sendKeys(pwd);
        registerBtn.click();
    }
	}


