package Utils;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataFolder 
{
	
	public String[][] getdata() throws IOException
	{
		XSSFWorkbook wb = new XSSFWorkbook("C:\\Users\\DHISRINI\\OneDrive - Capgemini\\Documents\\Selenium\\SeleniumFrameworkusingPOMCucumber\\StorageFeed\\newdata.xlsx");
		XSSFSheet ws = wb.getSheet("Sheet1");
		
		int rowcount = ws.getLastRowNum();
		System.out.println(rowcount);
		
		int columncount = ws.getRow(1).getLastCellNum();
		System.out.println(columncount);
		
		String[][] Data = new String[rowcount][columncount];
		
		for (int i = 1; i <= rowcount; i++) 
		{
			XSSFRow row = ws.getRow(i);
			for (int j = 0; j <columncount; j++) 
			{
				String AllData = row.getCell(j).getStringCellValue();
				Data[i-1][j] = AllData;
			}		
		}
		wb.close();
		return Data;
		}
		
	}
