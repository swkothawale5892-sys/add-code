package youTubeSDET;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Practice1 {


	@Test
	public void verifyTable() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2021/08/webtable-in-html.html");
		
		WebElement alldata = driver.findElement(By.xpath("//table[contains(@id,'customers')]"));
		System.out.println(alldata.getSize());
		
		
	 List<WebElement> allData = driver.findElements(By.xpath("//table[contains(@id,'customers')]//td"));
	
	 boolean status = false;
	 
	 for(WebElement data : allData ) {
			String value = data.getText();
			System.out.println(value);
			
			if(value.contains("Ola")) {
				status = true;
			
				System.out.println("ola contains in the table");
				break;
				
			}
			
			
		}
		
	}

}
