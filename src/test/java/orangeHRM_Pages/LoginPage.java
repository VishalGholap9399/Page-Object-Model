package orangeHRM_Pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.BaseTest;
import utilities.ExcelReadAndWrite;
import utilities.Functions;
import utilities.excel;




public class LoginPage extends BaseTest  {
	
	public LoginPage(WebDriver driver) {
		// TODO Auto-generated method stub
		 this.driver = driver;
	     PageFactory.initElements(driver, this);
	}
	


	@FindBy(xpath = "//input[@name='username']")
	WebElement UserName;
     
	@FindBy(xpath = "//input[@type='password']")
	WebElement Password; 

	@FindBy(xpath = "//button[@type='submit']")
	WebElement SubmitButton;
	
	@FindBy(xpath = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
	WebElement InvalidLogin;
	
	@FindBy(css = ".oxd-text.oxd-text--span.oxd-input-field-error-message.oxd-input-group__message")
	WebElement RequiredPassword;
	
	@FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")
	WebElement RequiredUserName;
	
	public void LoginAction() throws IOException  {
		if(excel.getData("Platform").equalsIgnoreCase("OrangeHRM")) {
			UserName.sendKeys(excel.getData("UserName"));
			Password.sendKeys(excel.getData("Password"));
			SubmitButton.click();
		}

	}
	
	public void RequiredPasswordValidation(String userN) {

		UserName.sendKeys(userN);
		SubmitButton.click();
		RequiredPassword.isDisplayed();
		
	}
	
	public void RequiredUserNameValidation(String paassword) {

		Password.sendKeys(paassword);
		SubmitButton.click();
		RequiredUserName.isDisplayed();
		
	}
	public void InValidLoginAction(String WuserN, String Wpaassword)    {
		
		UserName.sendKeys(WuserN);
		Password.sendKeys(Wpaassword);
		SubmitButton.click();
		Functions.Pause(2000);
		InvalidLogin.isDisplayed();
	}
	

	
}