package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OverallPage {

	 WebDriver driver;

	    @FindBy(xpath = "//table//tbody//tr")
	    public List<WebElement> tableRows;

	    public OverallPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    /*public void clickMake(int index){
	        tableRows.get(index).findElement(By.xpath("./td[2]/a")).click();
	    }*/

	    public void clickModel(int index){
	        tableRows.get(index).findElement(By.xpath("./td[3]/a")).click();
	    }
	}
