package utilities;

import java.time.LocalDate;
import java.time.LocalTime;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	static ExtentReports extent;
	
	public static ExtentReports getReporterObject() {
		// TODO Auto-generated method stub
		
		LocalTime currentTime = LocalTime.now();
		LocalDate currentDate = LocalDate.now();
		String path = System.getProperty("user.dir") + "\\" + currentDate.getDayOfMonth() + "_"
				+ currentTime.getMinute() + "_" + "index.html";
		System.out.println(path);
		ExtentSparkReporter repoter = new ExtentSparkReporter(path);
		repoter.config().setReportName("Automation Reports");
		repoter.config().setDocumentTitle("Test Result");
		extent = new ExtentReports();
		extent.attachReporter(repoter);
		extent.setSystemInfo("Tester", "Vishal");
		extent.setSystemInfo("Browser", BaseTest.browserName);
		return extent;
	}

}
