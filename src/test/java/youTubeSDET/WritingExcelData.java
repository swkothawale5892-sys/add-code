package youTubeSDET;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WritingExcelData {

	public static void main(String[] args) throws IOException {


		String filePath = System.getProperty("user.dir")+ "/testData/ADDfile.xlsx";


		FileOutputStream fis = new FileOutputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook();
    	XSSFSheet sheet = workbook.createSheet("Data");
		
		XSSFRow row1 = sheet.createRow(0);
		row1.createCell(0).setCellValue("NAME");
		row1.createCell(1).setCellValue("STATE");
		row1.createCell(2).setCellValue("RANK");
		
		XSSFRow row2 = sheet.createRow(1);
		row2.createCell(0).setCellValue("swapnil");
		row2.createCell(1).setCellValue("MH");
		row2.createCell(2).setCellValue("1");

		XSSFRow row3 = sheet.createRow(2);
		row3.createCell(0).setCellValue("ram");
		row3.createCell(1).setCellValue("KA");
		row3.createCell(2).setCellValue("2");
		
		workbook.write(fis);
		workbook.close();
		fis.close();
		
		System.out.println("file created successfully");
	}

}
