package page_object_model;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DriverManager {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver() {

        WebDriver webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();

        driver.set(webDriver);
       
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

   

    public static void quitDriver() {
        driver.get().quit();
        driver.remove();
 
    }
}