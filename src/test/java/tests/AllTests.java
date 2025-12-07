package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.BaseTest;
import pages.LoginPage;
import pages.ModelPage;
import pages.OverallPage;
import pages.ProfilePage;
import pages.RegistrationPage;
import org.testng.annotations.Listeners;
import utils.TestListener;

@Listeners(TestListener.class)
public class AllTests extends BaseTest{
	

	String dynamicLoginName;
    String dynamicFirstName;
    String dynamicLastName;
    String dynamicPassword;
    String dynamicComment;
	 // ---------------- TEST 1 : REGISTER USER ----------------
    @Test(priority = 1)
    public void registerUser() {
    	
    	long timestamp = System.currentTimeMillis();

        dynamicLoginName = "user_" + timestamp;
        dynamicFirstName = "FN_" + timestamp;
        dynamicLastName = "LN_" + timestamp;
        dynamicPassword = "Pass_" + timestamp;
        driver.findElement(By.className("btn-success-outline")).click();

        RegistrationPage reg = new RegistrationPage(driver);
        reg.register(dynamicLoginName, dynamicFirstName, dynamicLastName, dynamicPassword);

        WebElement successMessage=driver.findElement(By.className("alert-success"));

      Assert.assertEquals(successMessage.getText(),"Registration is successful", "Incorrect success message text.");
    }

    // ---------------- TEST 2 : LOGIN ----------------
    @Test(priority = 2)
    public void loginUser() {
        driver.get("https://buggy.justtestit.org");

        LoginPage login = new LoginPage(driver);
        login.login(dynamicLoginName, dynamicPassword);

        
       WebElement homepagemessage=driver.findElement(By.xpath("(//a[normalize-space()='Buggy Rating'])[1]"));
       
       Assert.assertEquals(homepagemessage.getText(),"Buggy Rating","Incorrect success message text.");
       
    }


    // ---------------- TEST 3 : VOTE ON CAR ----------------
    @Test(priority = 3, dependsOnMethods = {"loginUser"})
    public void voteForAnyCar() {
    	 System.out.println("Comment: " + dynamicComment);

        // Navigate to Overall table page
        driver.findElement(By.xpath("(//div[@class='card'])[3]")).click();
        OverallPage overall = new OverallPage(driver);

        // pick the FIRST make
        //overall.clickMake(0);

        // inside make page → pick FIRST model
        overall.clickModel(0);

        ModelPage model = new ModelPage(driver);
        model.vote(dynamicComment);

        WebElement votecardtext=driver.findElement(By.className("card-text"));
        Assert.assertEquals(votecardtext.getText(),"Thank you for your vote!","Incorrect success message text.");
    }

    // ---------------- TEST 4 : OPEN PROFILE ----------------
    @Test(priority = 4,dependsOnMethods = {"voteForAnyCar"})
    public void updateProfileInfo() {

        driver.findElement(By.xpath("(//a[normalize-space()='Profile'])[1]")).click();

        ProfilePage profile = new ProfilePage(driver);
        profile.updateBasicInfo(dynamicFirstName + "_edit", dynamicLastName+ "_edit");

        WebElement profilesavemessage=driver.findElement(By.className("alert-success"));
       Assert.assertEquals(profilesavemessage.getText(),"The profile has been saved successful","Incorrect success message text.");
   }
    
    

//  FAILED TEST CASES (BUG VALIDATION TESTS)
//------------------------------------------------------
    
@Test(priority = 5, dependsOnMethods = {"updateProfileInfo"})
public void genderShouldNotAllowSpecialChars() {

driver.findElement(By.xpath("(//a[normalize-space()='Profile'])[1]")).click();
ProfilePage profile = new ProfilePage(driver);

profile.gender.clear();
profile.gender.sendKeys("@@@###$$$");

profile.saveBtn.click();

Assert.assertTrue(
driver.getPageSource().contains("Invalid gender"),
"BUG: Gender accepted special characters (Expected FAIL)"
);
}

@Test(priority = 6, dependsOnMethods = {"updateProfileInfo"})
public void ageShouldNotAllowInvalidInput() {

driver.findElement(By.xpath("(//a[normalize-space()='Profile'])[1]")).click();
ProfilePage profile = new ProfilePage(driver);

profile.age.clear();
profile.age.sendKeys("abc@@@999");

profile.saveBtn.click();

Assert.assertTrue(
driver.getPageSource().contains("Invalid age"),
"BUG: Age accepted alphabets & special chars (Expected FAIL)"
);
}


@Test(priority = 7, dependsOnMethods = {"updateProfileInfo"})
public void samePasswordShouldNotBeAllowed() {

driver.findElement(By.xpath("(//a[normalize-space()='Profile'])[1]")).click();

ProfilePage profile = new ProfilePage(driver);

profile.currentPassword.sendKeys("dummy");
profile.newPassword.sendKeys("dummy");
profile.confirmNewPassword.sendKeys("dummy");

profile.saveBtn.click();

Assert.assertTrue(
driver.getPageSource().contains("cannot be same"),
"BUG: Accepts same password (Expected FAIL)"
);
}



//---------------- TEST 5 : LOGOUT ----------------
@Test(priority = 8)
public void logoutUser() {
driver.findElement(By.linkText("Logout")).click();
driver.navigate().refresh();

Assert.assertTrue(driver.getPageSource().contains("Login"));
}
 
}


