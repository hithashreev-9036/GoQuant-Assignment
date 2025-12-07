package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ModelPage {
	WebDriver driver;

    @FindBy(id="comment") public WebElement commentBox;
    @FindBy(xpath="//button[text()='Vote!']") public WebElement voteBtn;


    @FindBy(xpath="//table[contains(@class,'table')]/tbody/tr[1]/td[3]")
    public WebElement latestComment;

    public ModelPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void vote(String comment){
        if (comment != null && !comment.trim().isEmpty()) {
            commentBox.sendKeys(comment);
        }
        voteBtn.click();
    }
}
