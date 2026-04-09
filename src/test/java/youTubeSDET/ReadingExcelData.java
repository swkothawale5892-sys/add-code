package youTubeSDET;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadingExcelData {

	public static void main(String[] args) throws IOException {


	//	WebDriver driver = new ChromeDriver();
	//	driver.manage().window().maximize();
		String filePath = System.getProperty("user.dir")+ "/testData/New Microsoft Excel Worksheet.xlsx";

		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
	    XSSFSheet sheet = workbook.getSheet("Sheet1");
		
		int totalRows = sheet.getLastRowNum();
		int totalCells = sheet.getRow(1).getLastCellNum();
		
		System.out.println("rows = "+totalRows);
		System.out.println("cells = "+totalCells);

		for(int r=0; r<totalRows; r++) {
			XSSFRow currentRow = sheet.getRow(r);
			
			for(int c=0; c<totalCells; c++) {
			String cell = currentRow.getCell(c).toString();	
			System.out.println(cell);

			}	
		}
		workbook.close();
		fis.close();
	}

}
