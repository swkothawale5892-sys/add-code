package youTubeSDET;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ShadowDOM {

/*	public void oneTest(){


		WebDriver driver = new ChromeDriver();
		driver.get("https://dev.automationtesting.in/shadow-dom");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		SearchContext shadow = driver.findElement(By.cssSelector("div[id='shadow-root']")).getShadowRoot();
		
		 String txt = shadow.findElement(By.cssSelector("span[id='shadow-element']")).getText();
		System.out.println(txt);
		
	}   */
	
	@Test
	public void testDOM() {

		WebDriver driver = new ChromeDriver();
		driver.get("https://books-pwakit.appspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		SearchContext shadow = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
	      shadow.findElement(By.cssSelector("input[id='input']")).sendKeys("ABDUL KALAM");	
	
	
	}
	}
	
	

