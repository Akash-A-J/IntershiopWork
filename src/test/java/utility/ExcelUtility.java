package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

		// FileInputStream to read the Excel file
		static FileInputStream fis;
		// Workbook object representing the Excel workbook
		static XSSFWorkbook workbook;
		// Sheet object representing a specific Excel sheet
		static XSSFSheet sheet;
		// Method to read data from Excel based on row and column index
		public static String readExcel(int rowC,int colC) throws IOException {
			// Create FileInputStream for the Excel file
			fis=new FileInputStream("C:\\Users\\ajaka\\OneDrive\\Desktop\\intership\\automation\\Institution\\src\\test\\resources\\Book1.xlsx");
			// Load the Excel workbook
			workbook=new XSSFWorkbook(fis);
			// Access the first sheet in the workbook
			sheet=workbook.getSheetAt(0);
			// Read and return the cell value as String
			return sheet.getRow(rowC).getCell(colC).getStringCellValue();
			
		}
		
	}

