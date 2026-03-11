import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelfilereadwrite {

	public static void main(String[] args) throws IOException {
		
		String path="C:\\Users\\itscm\\SeleniumLearning\\files\\sample.xlsx";
		FileInputStream fp=new FileInputStream(path);
		XSSFWorkbook wb=new XSSFWorkbook(fp);
		XSSFSheet sheet=wb.getSheet("Sheet1");
		String[][] data1;
		for(int i=0;i<3;i++)
		{for(int j=0;j<3;j++)
		
		{
			XSSFRow row=sheet.getRow(i);
			XSSFCell cell=row.getCell(j);
			String[][] data1=new String[5][5];
		}
		}
		//XSSFRow row=sheet.getRow(0);
		//XSSFCell cell=row.getCell(0);
		//String[] data1=new String[5];
		//String data=cell.getStringCellValue();
		
		for(String[] s:data1)
		{
			for(String m:s[])
		System.out.println("data "+m);
		}
		

	}

}
