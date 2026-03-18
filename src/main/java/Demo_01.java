import java.awt.AWTException;
import java.awt.RenderingHints.Key;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demo_01 {
	protected static WebDriverWait wait;
	protected static JavascriptExecutor js;
	protected static WebDriver driver;
	public static void main(String[] args) throws InterruptedException, AWTException {

	  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		 js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);
		Robot bot = new Robot();
		String path = "C:\\Users\\visha\\Downloads\\XPath Guide.pdf";
		driver.get("https://demoqa.com/");
		String me = "Widgets";
		if (me.equalsIgnoreCase("Elements")) {
			WebElement ele = driver.findElement(By.xpath("//div/h5[text()='Elements']"));
			js.executeScript("arguments[0].scrollIntoView(true);", ele);
			ele.click();
			driver.findElement(By.xpath("//span[text()='Text Box']")).click();
			driver.findElement(By.id("userName")).sendKeys("Vishal");
			WebElement SB = driver.findElement(By.id("submit"));
			js.executeScript("arguments[0].scrollIntoView(true);", SB);
			wait.until(ExpectedConditions.elementToBeClickable(SB));
			SB.click();
			driver.findElement(By.xpath("//span[text()='Check Box']")).click();
			WebElement toggle = driver.findElement(By.xpath("//button[@title='Toggle']"));
			js.executeScript("arguments[0].scrollIntoView(true);", toggle);
			toggle.click();
			driver.findElement(By.xpath("//li/ol/li[3]/span/button")).click();
			driver.findElement(By.xpath("//span[text()='Excel File.doc']")).click();
			driver.findElement(By.xpath("//span[text()='Radio Button']")).click();
			WebElement RB = driver.findElement(By.xpath("//label[@for='impressiveRadio']"));
			js.executeScript("arguments[0].scrollIntoView(true);", RB);
			RB.click();
			driver.findElement(By.xpath("//label[@for='impressiveRadio']")).click();
			String text = driver.findElement(By.xpath("//p[@class=\"mt-3\"]")).getText();
			System.out.println(text);
			driver.findElement(By.xpath("//span[text()='Web Tables']")).click();
			List<WebElement> DB = driver.findElements(By.xpath("//span[@title='Delete']"));
			System.out.println(DB.size());
			js.executeScript("window.scrollBy(0,100)");
			for (int i = 0; i <= DB.size() - 1; i++) {
				List<WebElement> deleteButtons = driver.findElements(By.xpath("//span[@title='Delete']"));

				WebElement deleteBtn = deleteButtons.get(0); // always click first

				js.executeScript("arguments[0].scrollIntoView(true);", deleteBtn);
				wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();
				System.out.println(i);
			}
			WebElement ADDBTN = driver.findElement(By.id("addNewRecordButton"));
			ADDBTN.click();
			WebElement Fname = driver.findElement(By.id("firstName"));
			Fname.sendKeys("Vishal");
			WebElement Lname = driver.findElement(By.id("lastName"));
			Lname.sendKeys("Gholap");
			WebElement Email = driver.findElement(By.id("userEmail"));
			Email.sendKeys("Vishal123@gmail.com");
			WebElement age = driver.findElement(By.id("age"));
			age.sendKeys("26");
			WebElement Salary = driver.findElement(By.id("salary"));
			Salary.sendKeys("90000");
			WebElement Dep = driver.findElement(By.id("department"));
			Dep.sendKeys("SWTE");
			WebElement SubB = driver.findElement(By.id("submit"));
			SubB.click();
			driver.findElement(By.xpath("//span[text()='Buttons']")).click();
			Thread.sleep(2000);
			js.executeScript("window.scrollBy(0,100)");
			Thread.sleep(2000);
			WebElement DC = driver.findElement(By.id("doubleClickBtn"));
			action.doubleClick(DC).build().perform();
			Thread.sleep(2000);
			WebElement RC = driver.findElement(By.id("rightClickBtn"));
			js.executeScript("arguments[0].scrollIntoView(true);", RC);
			action.contextClick(RC).build().perform();
			Thread.sleep(2000);
			WebElement DdC = driver.findElement(By.xpath("//button[text()='Click Me']"));
			js.executeScript("arguments[0].scrollIntoView(true);", DdC);
			action.doubleClick(DdC).build().perform();
			driver.findElement(By.xpath("//span[text()='Links']")).click();
			WebElement linkH = driver.findElement(By.id("simpleLink"));
			js.executeScript("arguments[0].scrollIntoView(true);", linkH);
			linkH.click();
			Thread.sleep(2000);
			String pid = driver.getWindowHandle();
			Set<String> Windowss = driver.getWindowHandles();
			String Ptitle = driver.getCurrentUrl();
			System.out.println("perent window title is : " + Ptitle);
			for (String window : Windowss) {
				if (!window.equals(pid)) {

					driver.switchTo().window(window);
				}
			}
			Thread.sleep(1000);
			WebElement el = driver.findElement(By.xpath("//div/h5[text()='Elements']"));
			js.executeScript("arguments[0].scrollIntoView(true);", el);
			wait.until(ExpectedConditions.elementToBeClickable(el));
			el.click();
			String Ctitle = driver.getCurrentUrl();
			System.out.println("child window title is : " + Ctitle);
			Thread.sleep(4000);
			driver.close();
			driver.switchTo().window(pid);
			driver.findElement(By.xpath("//span[text()='Broken Links - Images']")).click();
			driver.findElement(By.xpath("//span[text()='Upload and Download']")).click();
			WebElement FF = driver.findElement(By.id("uploadFile"));
			js.executeScript("arguments[0].scrollIntoView(true);", FF);
			FF.sendKeys(path);

		}
		if (me.equalsIgnoreCase("Alert")) {
			WebElement el1 = driver.findElement(By.xpath("//div/h5[text()='Alerts, Frame & Windows']"));
			js.executeScript("arguments[0].scrollIntoView(true);", el1);
			wait.until(ExpectedConditions.elementToBeClickable(el1));
			el1.click();
			driver.findElement(By.xpath("//span[text()='Alerts']")).click();
			WebElement b1 = driver
					.findElement(By.xpath("//span[text()='Click Button to see alert ']/../../div/button"));
			js.executeScript("arguments[0].scrollIntoView(true);", b1);
			b1.click();
			driver.switchTo().alert().accept();
			WebElement b2 = driver.findElement(By.xpath("(//button[text()='Click me'])[2]"));
			b2.click();
			wait.until(ExpectedConditions.alertIsPresent());
			driver.switchTo().alert().accept();
			WebElement b3 = driver.findElement(By.xpath("(//button[text()='Click me'])[3]"));
			js.executeScript("arguments[0].scrollIntoView(true);", b3);
			b3.click();
			wait.until(ExpectedConditions.alertIsPresent());
			driver.switchTo().alert().dismiss();
			WebElement b4 = driver.findElement(By.xpath("(//button[text()='Click me'])[4]"));
			js.executeScript("arguments[0].scrollIntoView(true);", b4);
			b4.click();
			wait.until(ExpectedConditions.alertIsPresent());
			driver.switchTo().alert().sendKeys("hello");
			driver.switchTo().alert().accept();
			driver.findElement(By.xpath("//span[text()='Frames']")).click();
			WebElement f1 = driver.findElement(By.id("frame1"));
			driver.switchTo().frame(f1);
			WebElement h1 = driver.findElement(By.id("sampleHeading"));
			System.out.println(h1.getText());
			driver.switchTo().defaultContent();
			WebElement net = driver.findElement(By.xpath("//span[text()='Nested Frames']"));
			js.executeScript("arguments[0].scrollIntoView(true);", net);
			net.click();
			driver.switchTo().frame(driver.findElement(By.id("frame1")));
			WebElement chf = driver.findElement(By.xpath("//iframe[@srcdoc='<p>Child Iframe</p>']"));
			driver.switchTo().frame(chf);
			WebElement childfele = driver.findElement(By.xpath("//p[text()='Child Iframe']"));
			System.out.println(childfele.getText());
			driver.switchTo().defaultContent();
		}
		if (me.equalsIgnoreCase("Widgets")) {
			String Month = "March";
			WebElement el1 = driver.findElement(By.xpath("//div/h5[text()='Widgets']"));
			js.executeScript("arguments[0].scrollIntoView(true);", el1);
			wait.until(ExpectedConditions.elementToBeClickable(el1));
			reTry(el1, 3);
			// el1.click();
			WebElement Accordian = driver.findElement(By.xpath("//span[text()='Accordian']"));
			WaitAndClickWithScrollmy(Accordian);
			WebElement p1 = driver.findElement(By.xpath("//button[contains(text(),'Where does it come from?')]"));
			js.executeScript("arguments[0].scrollIntoView(true);", p1);
			wait.until(ExpectedConditions.elementToBeClickable(p1));
			p1.click();
			Thread.sleep(1000);
			WebElement p2 = driver.findElement(By.xpath("//button[contains(text(),'Why do we use it?')]"));
			js.executeScript("arguments[0].scrollIntoView(true);", p2);
			p2.click();
			WebElement Auto_Complete = driver.findElement(By.xpath("//span[text()='Auto Complete']"));
			WaitAndClickWithScrollmy(Auto_Complete);
			WebElement drop = driver.findElement(By.id("autoCompleteMultipleInput"));
			drop.sendKeys("gre");
			drop.sendKeys(Keys.ENTER);
			WebElement dp = driver.findElement(By.xpath("//span[text()='Date Picker']"));
			js.executeScript("arguments[0].scrollIntoView(true);", dp);
			dp.click();
			Thread.sleep(1000);
			WebElement date = driver.findElement(By.id("datePickerMonthYearInput"));
			js.executeScript("arguments[0].scrollIntoView(true);", date);
			Thread.sleep(1000);
			date.click();
			bot.delay(2000);
			bot.keyPress(KeyEvent.VK_CONTROL);
			bot.keyPress(KeyEvent.VK_A);
			bot.keyRelease(KeyEvent.VK_CONTROL);
			bot.keyRelease(KeyEvent.VK_A);
			bot.keyPress(KeyEvent.VK_BACK_SPACE);
			bot.keyRelease(KeyEvent.VK_BACK_SPACE);
			bot.delay(1000);
			date.sendKeys("01/25/2024");
			date.sendKeys(Keys.ENTER);
			WebElement ndate = driver.findElement(By.id("dateAndTimePickerInput"));
			js.executeScript("arguments[0].scrollIntoView(true);", ndate);
			ndate.click();
			WebElement cMonth = driver
					.findElement(By.xpath("//button[@class='react-datepicker__month-read-view']"));
			js.executeScript("arguments[0].scrollIntoView(true);", cMonth);
			cMonth.click();
			WebElement NameMonth = driver.findElement(By.xpath("//div[text()='" + Month + "']"));
			wait.until(ExpectedConditions.elementToBeClickable(NameMonth)).click();
			WebElement YMonth = driver.findElement(By.xpath("//button[@class='react-datepicker__year-read-view']"));
			js.executeScript("arguments[0].scrollIntoView(true);", YMonth);
			YMonth.click();
			String expectedYear = "1999";
			String Edate = "9";

			while (true) {
				List<WebElement> years = driver
						.findElements(By.xpath("//div[@class='react-datepicker__year-dropdown']/div"));

				boolean yearFound = false;

				for (WebElement y : years) {
					if (y.getText().equals(expectedYear)) {
						y.click();
						yearFound = true;
						break;
					}
				}

				if (yearFound) {
					break;
				}

				// click up arrow to load older years
				WebElement upBtn = driver.findElement(By.xpath(
						"//a[@class='react-datepicker__navigation react-datepicker__navigation--years react-datepicker__navigation--years-previous']"));
				upBtn.click();
			}

			WebElement mdate = driver.findElement(By.xpath("//div[@role='rowgroup']/div/div[text()='" + Edate + "']"));
			
			WaitAndClick(mdate);
			WebElement Tdate = driver
					.findElement(By.xpath("//ul[@class='react-datepicker__time-list']/li[text()='22:00']"));
			Tdate.click();
			WebElement sliderr = driver.findElement(By.xpath("//span[text()='Slider']"));
			js.executeScript("arguments[0].scrollIntoView(true);", sliderr);
			sliderr.click();
			WebElement sl = driver.findElement(By.xpath("//input[@type='range']"));
			js.executeScript("arguments[0].scrollIntoView(true);", sl);
			// sl.sendKeys("50");
			action.dragAndDropBy(sl, 0, 0).perform();
			action.dragAndDropBy(sl, 50, 0).perform();
			js.executeScript("window.scrollBy(0,1000)");
			WebElement Smenu = driver.findElement(By.xpath("//span[text()='Select Menu']"));
			//waitAndClickWithScrollgpt(Smenu);
			js.executeScript("arguments[0].click();", Smenu);
			WebElement e = driver.findElement(By.id("withOptGroup"));
			js.executeScript("arguments[0].scrollIntoView(true);", e);
			WebElement op1 = driver.findElement(By.xpath("(//div[@id='withOptGroup']/div/div)[1]"));
			wait.until(ExpectedConditions.elementToBeClickable(op1)).click();
			WebElement d1 = driver.findElement(By.xpath("//div[contains(text(),'Group 1, option 2')]"));
			d1.click();
			WebElement d2 = driver.findElement(By.xpath("(//div[@id='selectOne']/div/div)[1]"));
			wait.until(ExpectedConditions.elementToBeClickable(d2)).click();
			WebElement mr = driver.findElement(By.xpath("//div[text()='Mr.']"));
			mr.click();
			WebElement dropD = driver.findElement(By.id("cars"));
			Select s = new Select(dropD);
			s.selectByVisibleText("Opel");
			s.selectByVisibleText("Audi");

		}

//		driver.get("https://www.facebook.com/");
//	List<WebElement> links=	driver.findElements(By.tagName("a"));
//	System.out.println(links.size());
//	
//	
//	for(WebElement url:links) {
//		
//		String og_url=url.getAttribute("href");
//		
//		check(og_url);
//	}
//	
//	
//	
//	driver.quit();
//		
//		
//		
//	}
//	
//	public static void check(String Url)   {
//		try {
//		
//			URL url=new URL(Url);
//			HttpURLConnection connection=(HttpURLConnection)url.openConnection();
//			connection.setRequestMethod("GET");
//			connection.connect();
//			
//			int responsecode=connection.getResponseCode();
//			
//			
//			
//		if(responsecode==200) {
//			  System.out.println(url + " is UP ✅");
//		}else {
//			 System.out.println(url + " is DOWN ❌ (Status Code: " + responsecode + ")");
//		}
//		}catch(Exception e) {
//			  System.out.println(Url + " is INVALID ❌");		}
//		
	}

	public static void reTry(WebElement ele, int maxTryCount) {
		int trycount = 0;

		while (trycount < maxTryCount) {
			System.out.println(trycount);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(ele));
				ele.click();
				return;
			} catch (Exception e) {
				trycount++;
			}
		}

	}

	public static void WaitAndClick(WebElement ele) {
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		ele.click();
	}
	public static void WaitAndClickWithScrollmy(WebElement ele) {
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
		ele.click();
	}
	public static void waitAndClickWithScrollgpt(WebElement ele) {

	    wait.until(ExpectedConditions.visibilityOf(ele));
	    try {
			Thread.sleep(3);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    js.executeScript("window.scrollBy(0,500)");
	    js.executeScript(
	        "arguments[0].scrollIntoView({block: 'center'});", ele);

	    wait.until(ExpectedConditions.elementToBeClickable(ele));

	    ele.click();
	}
	

}
