import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class excelDataReadOpration {

	static String filePath = System.getProperty("user.dir") + "/Data/Book.xlsx";
	static String sheetName = "Sheet1";

	public static String getValueForExecuteY(String headerName) throws IOException {
		FileInputStream fis = new FileInputStream(filePath);
		Workbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheet(sheetName);

		// Read headers
		Row headerRow = sheet.getRow(0);
		Map<String, Integer> headerMap = new HashMap<>();
		for (Cell cell : headerRow) {
			headerMap.put(cell.getStringCellValue().trim(), cell.getColumnIndex());
		}

		int executeColIndex = headerMap.get("Execute");
		int targetColIndex = headerMap.get(headerName);

		String value = "";

		// Loop through rows
		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
			Row row = sheet.getRow(i);
			if (row != null) {
				Cell executeCell = row.getCell(executeColIndex);
				if (executeCell != null && executeCell.getStringCellValue().equalsIgnoreCase("Y")) {
					Cell targetCell = row.getCell(targetColIndex);
					if (targetCell == null) {
						value = "";
					} else {
						value = targetCell.toString();
						System.out.println(value);
					}
					break; // only first Y
				}
			}
		}

		workbook.close();
		fis.close();
		return value;
	}

	// 🔹 Example usage
	public static void main(String[] args) throws IOException {

		String username = getValueForExecuteY("UserName");
		System.out.println("Username where Execute=Y: " + username);

		String PAN = getValueForExecuteY("PAN");
		System.out.println("PAN where Execute=Y: " + PAN);

		String password = getValueForExecuteY("Password");
		System.out.println("Password where Execute=Y: " + password);
	}
}
