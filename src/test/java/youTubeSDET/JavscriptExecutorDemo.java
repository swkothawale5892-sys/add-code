package youTubeSDET;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavscriptExecutorDemo {

	
	public static void main(String[] args) throws InterruptedException {
		
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://testautomationpractice.blogspot.com/");
	
	WebElement inputbox = driver.findElement(By.cssSelector(".form-control"));
	
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("arguments[0].setAttribute('value','swapnil')", inputbox);
	
	WebElement radioButton = driver.findElement(By.cssSelector("#male"));
	js.executeScript("arguments[0].click()",radioButton);
	
	js.executeScript("window.scrollBy(0,1200)");
	
	//scroll till particular element is visible
	
	WebElement ele = driver.findElement(By.xpath("//a[contains(text(),'merrymoonmary')]"));
	js.executeScript("arguments[0].scrollIntoView()", ele);
	
	Thread.sleep(4000);
	js.executeScript("document.body.style.zoom='50%'");
	
	}
}