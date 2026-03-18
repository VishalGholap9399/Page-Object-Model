package orangeHRM_Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.BaseTest;
import utilities.Functions;

public class DashBoardPage extends BaseTest {
	

	public DashBoardPage(WebDriver driver) {
		// TODO Auto-generated method stub
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath = "(//a[@class='oxd-main-menu-item'])[1]")
	WebElement Admintab;
	
	public void GoingToAdminTab() {
		// TODO Auto-generated method stub
		Functions.Wait(driver, 5, Admintab);
		Admintab.click();

	}
	

}
