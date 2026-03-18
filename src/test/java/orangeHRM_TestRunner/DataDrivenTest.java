package orangeHRM_TestRunner;

import java.io.IOException;

import org.testng.annotations.Test;

import utilities.ExcelReadAndWrite;

public class DataDrivenTest {
	String path;
	String topath;
	@Test
	public void t1() throws IOException {
		
		try {
			 path = System.getProperty("user.dir")+"/Data/Book.xlsx";
			 topath= System.getProperty("user.dir")+"/Data/mydata.xlsx";
			 ExcelReadAndWrite.loadExcel(path, "sheet1");
		} catch (Exception e) {
			System.out.println(path+" not found");
		}
		 

		

		String UserName = ExcelReadAndWrite.getCellData(1, 0);
		String UserPass = ExcelReadAndWrite.getCellData(1, 1);
		System.out.println(UserName + " " + UserPass);
		
		ExcelReadAndWrite.setCellData(topath, 1, 2, "pass");
		
		String UserName1 = ExcelReadAndWrite.getCellData(2, 0);
		String UserPass1 = ExcelReadAndWrite.getCellData(2, 1);
		
		System.out.println(UserName1 + " " + UserPass1);
		
		ExcelReadAndWrite.setCellData(topath, 2, 2, "pass");
		
		
		
		
		
		ExcelReadAndWrite.closeWorkbook();
	}

}
