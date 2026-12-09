package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class TestExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		// loacte xcel path
    FileInputStream fis= new FileInputStream("C:\\Users\\Mallagoni samiksha\\OneDrive\\Desktop\\orgnames.xlsx");
    
    	//open workbook mode
    	Workbook wb=WorkbookFactory.create(fis);
    	
    	//get connect with sheet
    	 Sheet s=wb.getSheet("org");
    	 
    	 //get connect witn row
    	 Row r=s.getRow(1);
    	 Row r1=s.getRow(2);
    	 
    	 //get connect with 2nd cell
    	 Cell c=r.getCell(3);
    	 Cell c1=r.getCell(2);
    	 
    	 String data=c.getStringCellValue();
    	 String data1=c1.getStringCellValue();
    	 System.out.println(data);
    	 System.out.println(data1);
    	 wb.close();
    	
    	
	}
	
	
	

}
