package utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Functions {

	WebDriver driver;

	public Functions(WebDriver driver) {
		// TODO Auto-generated method stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public static void Wait(WebDriver driver, int Time, WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Time));
		wait.until(ExpectedConditions.elementToBeClickable(ele));

	}

	public static void Pause(int time) {
		try {
			Thread.sleep(time);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
