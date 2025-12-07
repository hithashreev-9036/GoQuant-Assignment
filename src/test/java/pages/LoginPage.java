package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;

    @FindBy(name="login") public WebElement username;
    @FindBy(name="password") public WebElement password;
    @FindBy(xpath="//button[text()='Login']") public WebElement loginBtn;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String user, String pwd){
        username.clear();
        username.sendKeys(user);
        password.clear();
        password.sendKeys(pwd);
        loginBtn.click();
    }
}

