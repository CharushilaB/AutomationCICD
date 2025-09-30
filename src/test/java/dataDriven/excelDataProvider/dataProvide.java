package dataDriven.excelDataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProvide {
	//multiple sets of data to our tests
	//array publicexcelDataProvider
	//5 sets of data as 5 arrays from data provider to your tests
	//then your test will run 5 times with 5 separate sets of data(arrays)
	
	@Test(dataProvider="driveTest")
	public void testCaseData(String greeting, String communication, String id) {
		System.out.println(greeting+communication+id);
	}
	
	
    DataFormatter formatter = new DataFormatter();
	@DataProvider(name="driveTest")
	public Object[][] getData() throws IOException {
		//Object[][] data = { {"hello","text","1"}, {"bye","message","143"}, {"solo","call","453"} };
		//Object data[][] = new Object[2][3];
		//data[0][0] = "hello";
		//data[0][1] = "text";
		//data[0][2] = 1;
		//data[1][0] = "bye";
		//data[1][1] = "message";
		//data[1][2] = 143; and so on...
		//return data
		//every row of excel should be sent to 1 array
		FileInputStream fis = new FileInputStream("/home/charushilabhosale/Documents/excelDriven.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet = wb.getSheetAt(0);
		//each row stored as one array
		int rowCount = sheet.getLastRowNum(); 
		//to skip empty rows use sheet.getLastRowNum() instead of getPhysicalNumberOfRows() 
		XSSFRow row = sheet.getRow(0);//row = 0
		int colCount = row.getLastCellNum();
		//we don't want 1st row thats why rowCount-1 
		Object data[][] = new Object[rowCount-1][colCount];
		for(int i=0; i<rowCount-1; i++) {
			//here rows starts from i+1 skips 1st row //row = 1
			row = sheet.getRow(i+1);
			for(int j=0; j<colCount; j++) {
				XSSFCell cell = row.getCell(j);
			    data[i][j] = formatter.formatCellValue(cell); //formatter sends each cell value as string
			}
		}
		return data;
	}	
}
