package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReadAndWrite {

	static XSSFWorkbook workbook;
	static XSSFSheet sheet;

	public static void loadExcel(String filePath, String SheetName) throws IOException {
		FileInputStream fis = new FileInputStream(filePath);
		workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheet(SheetName);
	}

	public static String getCellData(int row, int col) {

		XSSFCell cell=sheet.getRow(row).getCell(col);
		if(cell.getCellType()==CellType.STRING) {
			return cell.getStringCellValue();
		}else if(cell.getCellType()==CellType.NUMERIC) {
			return String.valueOf(cell.getNumericCellValue());
		}
		return"";
		
	}

	public static void setCellData(String filePath, int row, int col, String data) throws IOException {

		XSSFRow RowObj = sheet.getRow(row);
		if (RowObj == null) {
			RowObj.getSheet().createRow(row);
		}

		XSSFCell cell = RowObj.createCell(col);
		cell.setCellValue(data);

		FileOutputStream outfile = new FileOutputStream(filePath);
		workbook.write(outfile);
		outfile.close();
	}

	public static void closeWorkbook() throws IOException {
		workbook.close();
	}

}
