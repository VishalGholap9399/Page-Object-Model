package utilities;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class Listners extends BaseTest implements ITestListener {
	ExtentTest test;
	String TeatcaseName;
	ExtentReports extent = ExtentReporterNG.getReporterObject();

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
		String testDescription = result.getMethod().getDescription();
		test = extent.createTest(result.getMethod().getMethodName() + " : -  " + testDescription);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		String testName = result.getName();
		String testDescription = result.getMethod().getDescription();
		test.pass("Test Passes");
		test.log(Status.INFO, "This is test : " + testName + " and it is About " + testDescription);
		TeatcaseName = result.getMethod().getMethodName();
		ITestListener.super.onTestSuccess(result);

		test.addScreenCaptureFromBase64String(takess64(driver, TeatcaseName), result.getMethod().getMethodName());
//		TeatcaseName = result.getMethod().getMethodName();
//		ITestListener.super.onTestSuccess(result);
//		test.pass("Test got Passed!!");
//		try {
//			test.addScreenCaptureFromPath(GetScreenShot(driver, TeatcaseName), result.getMethod().getMethodName());
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}

	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		
		TeatcaseName = result.getMethod().getMethodName();
		test.fail(result.getThrowable() + TeatcaseName);
		test.fail("Test got Failed");
		if (test != null) {
			test.fail("Test failed: " + result.getThrowable());
		} else {
			System.out.println("ExtentTest object is null in onTestFailure");
		}
		test.addScreenCaptureFromBase64String(takess64(driver, TeatcaseName), result.getMethod().getMethodName());
		try {

			test.addScreenCaptureFromPath(GetScreenShot(driver, TeatcaseName), result.getMethod().getMethodName());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
		extent.flush();
	}

}
