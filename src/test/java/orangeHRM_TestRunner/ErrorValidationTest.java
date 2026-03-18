package orangeHRM_TestRunner;

import org.testng.annotations.Test;

import orangeHRM_Pages.LoginPage;
import utilities.BaseTest;

public class ErrorValidationTest extends BaseTest {
	
	@Test(priority = 2,enabled = true)
	public void CheckUserNameValidation() {
		// TODO Auto-generated method stub
		
		LoginPage lPage = new LoginPage(driver);
		lPage.RequiredUserNameValidation("sagar");
	}
	

	@Test(priority = 3,enabled = true)
	public void CheckUserPasswordValidation() {
		// TODO Auto-generated method stub
		LoginPage lPage = new LoginPage(driver);
		lPage.RequiredPasswordValidation("Abcd123");
	}
	

	@Test(priority = 1)
	public void CheckInvalidLoginValidation() throws InterruptedException {
		// TODO Auto-generated method stub
		LoginPage lPage = new LoginPage(driver);
		lPage.InValidLoginAction("sham", "Sham123");
	}
	

}
