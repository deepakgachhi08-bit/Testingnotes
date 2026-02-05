package Day1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class xlfileread {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		FileInputStream file=new FileInputStream("C:\\Users\\Welcome\\Downloads\\MyfirstRepo-master\\MyfirstRepo-master\\seleniumproj\\xldata\\mydata.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook(file);
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		
		int totrow = sheet.getLastRowNum();
		int totalcel= sheet.getRow(totrow).getLastCellNum();
		
		System.out.println(totrow);
		System.out.println(totalcel);
		
		for(int r=0;r<=totrow;r++)
		{
			XSSFRow currrow=sheet.getRow(r);
			for(int c=0;c<totalcel;c++)
			{
				XSSFCell cell=currrow.getCell(c);
				System.out.print(cell.toString()+"\t");
			}
			System.out.println();
		}
		
		workbook.close();
		file.close();
	}

}
