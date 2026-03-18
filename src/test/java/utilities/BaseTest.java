package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Properties;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

	protected WebDriver driver;
	static String DestinationFile;
	static String browserName;
	String xls_path;
	String xls_topath;

	@BeforeMethod
	public void setUp() {
		//Properties Setup
		Properties prop = new Properties();
		try (FileInputStream fileInput = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\main\\resources\\Global.properties")) {
			prop.load(fileInput);
		} catch (IOException e) {
			e.printStackTrace();
		}

		try {
			xls_path = System.getProperty("user.dir")+"/Data/Book.xlsx";
			xls_topath= System.getProperty("user.dir")+"/Data/mydata.xlsx";
			 ExcelReadAndWrite.loadExcel(xls_path, "sheet1");
		} catch (Exception e) {
			System.out.println(xls_path+" not found");
		}
		 
		
		
		
		
		browserName = prop.getProperty("browser");
		System.out.println(browserName);

		// Initialize the driver based on the browser
		if (browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			driver.get(prop.getProperty("TestURL"));
		} else if (browserName.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
			driver.get(prop.getProperty("TestURL"));
		}

		// Set implicit wait and maximize window
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();

		// Navigate to the URL if needed
		// driver.get(prop.getProperty("TestURL"));
	}

	public String GetScreenShot(WebDriver driver, String TeatcaseName) throws IOException {


		File SourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		// Create directories for year, month, and date
		LocalDate currentDate = LocalDate.now();
		Timely_Reports_Struture.createReportDirectories(currentDate.getYear(), currentDate.getMonthValue(),
				currentDate.getDayOfMonth());
		LocalDate currentMin = LocalDate.MIN;
		LocalTime currentTime = LocalTime.now();

		// Define the folder where you want to save the screenshot
		String DestinationFile1 = "Reports/" + currentDate.getYear() + "/"
				+ String.format("%02d", currentDate.getMonthValue()) + "/"
				+ String.format("%02d", currentDate.getDayOfMonth());

		String DestinationFile = DestinationFile1 + "/" + TeatcaseName + currentTime.getMinute()
				+ currentTime.getSecond() + ".png";

		// Save the screenshot to the specified folder
		/*
		FileUtils.copyFile(SourceFile, new File(DestinationFile));
		System.out.println("Screenshot saved to: " + DestinationFile);
		*/
		return DestinationFile;
		
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit(); // Use quit() instead of close() to close the entire browser window
			System.out.println("Tear Down Successful");
		}
	}

	public String takess64(WebDriver driver, String teatcaseName) {
		// TODO Auto-generated method stub
		String base64ss = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
		return base64ss;

	}

}