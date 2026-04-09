package youTubeSDET;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardAction1 {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.get("https://demo.nopcommerce.com/");
		
		WebElement register = driver.findElement(By.xpath("//a[@class='ico-register']"));
		Actions a = new Actions(driver);
		a.keyDown(Keys.CONTROL).click(register).keyUp(Keys.CONTROL).perform();
		
		List<String> allwin =new ArrayList( driver.getWindowHandles());
		
		driver.switchTo().window(allwin.get(1));
		
		driver.findElement(By.xpath("//input[@name='FirstName']")).sendKeys("swapnil");
		
		
		
		
		
		
	}

}
