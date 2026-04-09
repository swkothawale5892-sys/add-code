package youTubeSDET;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pagination_webTable {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		driver.get("https://datatables.net/examples/advanced_init/dt_events.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		
		String str = driver.findElement(By.xpath("//div[@id='example_info']")).getText();
		System.out.println(str);
		
		 int totalPages = Integer.parseInt(str.substring(str.indexOf("of ")+2, str.indexOf("entries")-1).trim());
		System.out.println("Total number of pages is  "+ totalPages);
		
		for (int i=1; i<=5; i++) {
			
			if(i>1) {
			WebElement activePage = driver.findElement(By.xpath("//button[normalize-space()="+i+"]"));
			activePage.click();
			
			Thread.sleep(3000);
			}
			
			int noOfRows = driver.findElements(By.xpath("//table[@id='example']//tbody//tr")).size();
		//	System.out.println(noOfRows);
			
			for(int r=1; r<noOfRows; r++) {
			String customerNmae = driver.findElement(By.xpath("//table[@id='example']//tbody//tr["+r+"]//td[1]")).getText();
			
			String customerPosition = driver.findElement(By.xpath("//table[@id='example']//tbody//tr["+r+"]//td[2]")).getText();
			
			String office = driver.findElement(By.xpath("//table[@id='example']//tbody//tr["+r+"]//td[3]")).getText();
			
			
			System.out.println(customerNmae+"      "+customerPosition+"     "+ office);
			}
		}
	}

}
