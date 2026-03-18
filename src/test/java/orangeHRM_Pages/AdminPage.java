package orangeHRM_Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.ExcelReadAndWrite;
import utilities.Functions;

public class AdminPage {
	

	WebDriver driver;
	public AdminPage(WebDriver driver) {
		// TODO Auto-generated method stub
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
//	 driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("vishal");
	@FindBy(xpath = "//input[@class='oxd-input oxd-input--active'])[2]")
	WebElement EmpName;
	
	@FindBy(xpath = "//div[@class='oxd-input-group oxd-input-field-bottom-space']//input[@class='oxd-input oxd-input--active']")
	WebElement userNameContainer;
	
	@FindBy(xpath = "//div[@class=\"oxd-grid-item oxd-grid-item--gutters\"]//input[@placeholder=\"Type for hints...\"]")
	WebElement empName;
	
	@FindBy(xpath ="(//div[@class=\"oxd-select-wrapper\"])[1]")
	WebElement userRoleDropdown;

	@FindBy(xpath = "//div[@class='oxd-select-text-input'][normalize-space()='Admin']")
	WebElement adminOption;
	
	@FindBy(xpath = "//span[normalize-space()='User Management']")
	WebElement UserManagementTab;
	
	@FindBy(xpath = "//ul[@class='oxd-dropdown-menu']//li")
	WebElement UserOption;
	
	@FindBy(xpath = "//span[normalize-space()='Job']")
	WebElement JobTab;
	
	@FindBy(xpath = "//ul[@class='oxd-dropdown-menu']/li[5]")
	WebElement WorkShiftOption;
	
	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement AddButton;
	
	@FindBy(xpath = "(//input[@class=\"oxd-input oxd-input--active\"])[2]")
	WebElement ShiftNameInputBox;
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement SubmitButtonJob;
	
	@FindBy(xpath = "//*[contains(text(),'AfterNOON')]")
	WebElement shiftValidation;
	
	@FindBy(xpath = "(//i[@class=\"oxd-icon bi-trash\"])[1]")
	WebElement DeleteOption;
	
	@FindBy(xpath = "(//button[@class='oxd-button oxd-button--medium oxd-button--label-danger orangehrm-button-margin'])")
	WebElement YesButton;
	
	@FindBy(xpath = "(//nav/ul/li)[3]")
	WebElement OrganizationTab;
	
	@FindBy(xpath = "(//button[@class=\"oxd-icon-button\"]/i[@class=\"oxd-icon bi-chevron-down\"])[1]")
	WebElement FirstOption;
	
	@FindBy(xpath = "//div[contains(text(),'Quality Assurance')]")
	WebElement QAValidation ;
	
	@FindBy(xpath = "//*[contains(text(),'Structure')]")
	WebElement sturaturOption ;
	
	
	
	public void AdminAction() throws InterruptedException {
		// TODO Auto-generated method stub
//		EmpName.sendKeys(Name);
		userNameContainer.sendKeys(ExcelReadAndWrite.getCellData(1, 2));
		empName.sendKeys(ExcelReadAndWrite.getCellData(1, 3));
		UserManagementTab.click();
		Functions.Pause(1000);
		UserOption.click();
		}
	public void JobMenuAction() throws InterruptedException {
		Functions.Wait(driver,10, JobTab);
		JobTab.click();
		WorkShiftOption.click();
		AddButton.click();
		Functions.Pause(3000);
		ShiftNameInputBox.sendKeys(ExcelReadAndWrite.getCellData(1, 4));
		SubmitButtonJob.click();
		Functions.Pause(3000);
		shiftValidation.isDisplayed();
		DeleteOption.click();
		YesButton.click();
		OrganizationTab.click();
		sturaturOption.click();
		FirstOption.click();
		QAValidation.isDisplayed();
		
		
		
	}


}
