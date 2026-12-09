package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadBackToExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\Mallagoni samiksha\\OneDrive\\Desktop\\orgnames.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("org");
		Row r=sh.getRow(1);
		Cell c=r.createCell(2);
		c.setCellValue("pass");
		
		FileOutputStream fos=new FileOutputStream("C:\\Users\\Mallagoni samiksha\\OneDrive\\Desktop\\orgnames.xlsx");
		wb.write(fos);
		wb.close();
		System.out.println("<===excecuted====>");
		
		
		
	}

}
