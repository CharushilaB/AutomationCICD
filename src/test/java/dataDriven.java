import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class dataDriven {
	public ArrayList<String> getData(String testCaseName) throws IOException {
	   ArrayList<String> a = new ArrayList<String>();
	   
	   FileInputStream fis = new FileInputStream("/home/charushilabhosale/Documents/testfile.xlsx");
	   XSSFWorkbook workbook = new XSSFWorkbook(fis);
	   //HSSFWorkbook workbook = new HSSFWorkbook(fis); //for xls
	   int sheets = workbook.getNumberOfSheets();
	   for(int i=0; i<sheets; i++) {
		  if(workbook.getSheetName(i).equalsIgnoreCase("test_data")){
		  XSSFSheet sheet =  workbook.getSheetAt(i);
			//HSSFSheet sheet =  workbook.getSheetAt(i);
		  //Identify Test Cases column by scanning entire 1st row
		  //Once column is identified then scan entire test cases column to identify purchase test
		  //Once purchase test is found, pull all the data & feed into test
		  Iterator <Row> rows = sheet.iterator(); //sheet is collection of rows
		  Row firstRow = rows.next(); 
		  Iterator <Cell> ce = firstRow.cellIterator();
		  int k = 0;
		  int column = 0;
		  //iterate through column
		  while(ce.hasNext()) {
			 Cell value = ce.next();
			 if(value.getStringCellValue().equalsIgnoreCase("TestCases")) 
			 {//desired column
				 column = k;
			 }
			 k++;
		  }	
			 System.out.println(column);
			 //iterate through all rows
		  while(rows.hasNext()) {
			  Row r = rows.next();
			  if(r.getCell(column).getStringCellValue().equalsIgnoreCase(testCaseName)) {
				  //fetch the data from purchase row
				Iterator <Cell> cv = r.cellIterator(); 
				while (cv.hasNext()) {
					Cell c = cv.next();
					if(c.getCellType() == CellType.STRING) {
					a.add(c.getStringCellValue()); }
					else {
						a.add(NumberToTextConverter.toText(c.getNumericCellValue()));
					}
				}
			  }
			  
		  }
		  
		   }
	   }
	   return a;
	   	}
	
}
