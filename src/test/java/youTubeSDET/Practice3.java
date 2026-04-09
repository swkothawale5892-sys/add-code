package youTubeSDET;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.google.common.io.Files;

public class Practice3 {

	@Test
	public void handleFrame() throws InterruptedException, AWTException {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		options.addArguments("--incognito");
	//	options.addArguments("--headless");
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.drf.com/");

		
		Thread.sleep(3000)	;
		driver.switchTo().frame(0);
        driver.findElement(By.xpath("//div[@id='adOverlayClose']")).click();
		driver.findElement(By.xpath("//iframe[@id='google_ads_iframe_/25704096/top-banner-970x250_ATF_1_0']")).click();
		
		  driver.findElement(RelativeLocator.with(By.tagName("a")).above(By.id("webcode")));
		
	}

		  @BeforeSuite
		  public void setupReport() {
		      ExtentSparkReporter spark = new ExtentSparkReporter("ExtentReport.html");
		      spark.config().setReportName("Automation Test Report");
		      spark.config().setDocumentTitle("Selenium Report");

		      ExtentReports extent = new ExtentReports();
		      extent.attachReporter(spark);

		      extent.setSystemInfo("OS", "Windows");
		      extent.setSystemInfo("Browser", "Chrome");
		  }
		      
		  @Test
		      public static String captureScreenshot(WebDriver driver) throws IOException {
		    	    TakesScreenshot ts = (TakesScreenshot) driver;
		    	    File src = ts.getScreenshotAs(OutputType.FILE);
		    	    String path = "screenshots/fail.png";
		    	    Files.copy(src, new File(path));
		    	    return path;
		    	}

		  }


