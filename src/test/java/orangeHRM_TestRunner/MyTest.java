package orangeHRM_TestRunner;
import java.io.IOException;

import org.testng.annotations.Test;

import orangeHRM_Pages.AdminPage;
import orangeHRM_Pages.DashBoardPage;
import orangeHRM_Pages.LoginPage;
import utilities.BaseTest;
import utilities.ExcelReadAndWrite;

public class MyTest extends BaseTest {
	
	@Test(enabled = true, description = "Login and cheking the functionalities ")
	public void loginTest() throws InterruptedException, IOException  {
		
		try {
			System.out.println("this is my test");
			LoginPage lPage = new LoginPage(driver);
			lPage.LoginAction();
			DashBoardPage dPage = new DashBoardPage(driver);
			dPage.GoingToAdminTab();
			AdminPage aPage = new AdminPage(driver);
			aPage.AdminAction();
			aPage.JobMenuAction();
		
		} catch (Exception e) {
			System.out.println(e);
		}
	}
	
	@Test(enabled = false,dependsOnMethods = "loginTest")
	public void DashBoardValidation() {
		
		try {
			DashBoardPage dPage = new DashBoardPage(driver);
			dPage.GoingToAdminTab();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
}