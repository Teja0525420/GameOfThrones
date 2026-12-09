package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class MultipleDataToRead {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream Fis=new FileInputStream("C:\\Users\\Mallagoni samiksha\\OneDrive\\Desktop\\orgnames.xlsx");
		//open workbook mode
    	Workbook wb=WorkbookFactory.create(Fis);
    	
    	//get connect with sheet
    	 Sheet s=wb.getSheet("org");
    	 
    	 
    	 int rowcount=s.getLastRowNum();
    	 for (int i = 0; i<=rowcount; i++) {
			Row row =s.getRow(i);
			
			String   colm1 =row.getCell(0).toString();
			String colm2=row.getCell(1).toString();
			String colm3=row.getCell(2).toString();
			String colm4=row.getCell(3).toString();
			
			System.out.println(colm1 + "\t"+ colm2+"\t"+ colm3 +"\t"+ colm4);	
		}
    		
    	 wb.close();
    	 
	}

}
