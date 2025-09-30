package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadWriteExcelFile {

    public static void main(String[] args) throws IOException {
        final String filePath = "/home/charushilabhosale/Documents/Sample.xlsx";
        writeFile(filePath);
        readFile(filePath);
    }

    // Function to write data to Excel
    public static void writeFile(String filePath) {
        // Sample data
        Object[][] data = {
            {1, "Charu", "QA"},
            {2, "Neha", "HR"},
            {3, "Giru", "Admin"}
        };

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Sheet1");

            // Declare Header row & set data
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("ID");
            header.createCell(1).setCellValue("Name");
            header.createCell(2).setCellValue("Department");

            // Data rows
            int rowNum = 1;
            for (Object[] rowData : data) {
                Row row = sheet.createRow(rowNum++);
                for (int i=0; i<rowData.length; i++) { //keeps adding rows until there is data in object[].
                    row.createCell(i).setCellValue(rowData[i].toString());
                }
            }

            // Auto-size columns
            for (int i = 0; i < 3; i++) {
                sheet.autoSizeColumn(i);//This line automatically resizes column i 
                //in the Excel sheet so that its width fits the content inside that column.
            }

            // Write to file
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
                System.out.println("✅ Excel file written successfully: " + filePath);
            }

        } catch (IOException e) {
            System.out.println("❌ Error while writing Excel file: " + e.getMessage());
        }
    }

    // Function to read data from Excel
    public static void readFile(String filePath) {
    	
        System.out.println("Reading data from Excel:");
        
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

             Sheet sheet = workbook.getSheetAt(0);

             for (Row row : sheet) {
                for (Cell cell : row) {
                    System.out.print(cell.toString() + "\t");// \t It inserts a horizontal tab space in a string.
                }
                System.out.println(); // new line after each row
            }

        } catch (IOException e) {
            System.out.println("❌ Error while reading Excel file: " + e.getMessage());
        }
    }
}
/*🧠 Summary:
 To remember -  row.createCell(i).setCellValue(rowData[i].toString());

rowNum = 1 → Start writing from row 1.


Outer loop → Iterates over each row in your data.


Inner loop → Iterates over each cell in a row and writes to the Excel sheet.


toString() is used to convert any type of object into a string for the cell.

*/
