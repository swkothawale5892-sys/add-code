package youTubeSDET;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerHandle {

	// this will used to call the future date
	static void futureDate(WebDriver driver, String month, String year, String date) {
		
		
		while(true) {
			
			String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
	    	String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			
			if(currentMonth.equals(month) && currentYear.equals(year)) {
				break;
			}
			
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
		
		List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td/a"));
		
		for(WebElement dt : allDates) {
			if(dt.getText().equals(date)) {
				dt.click();
				break;
			}
		}
		}
	
	
	//this will used to call the past date
	static void pastDate(WebDriver driver, String month, String year, String date) {
		
		while(true) {
			
			String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
	    	String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			
			if(currentMonth.equals(month) && currentYear.equals(year)) {
				break;
			}
			
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
		}
		
		List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td/a"));
		
		for(WebElement dt : allDates) {
			if(dt.getText().equals(date)) {
				dt.click();
				break;
			}
		}
		}
	
	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		String year = "2027";
		String month = "August";
		String date = "15";
		
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		futureDate(driver, month, year, date);
				
	}
}
