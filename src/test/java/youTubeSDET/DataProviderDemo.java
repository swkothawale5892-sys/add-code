package youTubeSDET;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {

	
	WebDriver driver;
	
	@BeforeClass
	void setUp() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	
	@Test(dataProvider="dp")
	void testLogin(String email, String password){
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
		driver.findElement(By.cssSelector("input[type='submit']")).click();
	}
	
	@Test
	void tearDown() {
		driver.close();
	}
	
	@DataProvider(name="dp")
	Object[][] loginData() {
		Object [][] data = {
				{"abc@gmai.com", "test@123"},
				{"xyz@gmail.com", "ert@123"},
				{"asd@gmail.com", "zxc@123"}
		};
		return data;
		
	}
}
