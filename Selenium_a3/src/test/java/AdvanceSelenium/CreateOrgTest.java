
package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class CreateOrgTest {
	@Test
	public void creteOrgTest(XmlTest test)throws IOException{
		//locate the path file
	   // FileInputStream fis=new FileInputStream( "C:/Users/Mallagoni samiksha/OneDrive/Desktop/commondata.properties");
	    //access property file
	  //  Properties pobj=new Properties();
	  //  pobj.load(fis);

		
		String BROWSER=test.getParameter("Browser");
		String URL=test.getParameter("Url")	;
		String USERNAME= test.getParameter("username");
		String PASSWORD=test.getParameter("password");
		
		//location of file path excel
		FileInputStream fis1=new FileInputStream("C:\\Users\\Mallagoni samiksha\\OneDrive\\Desktop\\orgnames.xlsx");
		//open work book
		Workbook wb=WorkbookFactory.create(fis1);
		//get connect with org sheet
	    Sheet sh=wb.getSheet("org");
	    
		Row r=sh.getRow(1);
	    
	    //reading  org name from excel
	    String orgname=r.getCell(1).toString();
	    
	    wb.close();
	    fis1.close();
	    
	    //launch the browser
	    WebDriver driver=null;
	    if (BROWSER.equals("chrome")) {
	    	driver=new ChromeDriver();
		}
	    else if (BROWSER.equals("Firefox")) {
	    	driver=new FirefoxDriver();		
		}
	    else if (BROWSER.equals("edgedriver")) {
	    	driver=new EdgeDriver();
		}
	    else {
			driver=new ChromeDriver();
		}
	    
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.manage().window().maximize();
	    
	    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	    driver.get(URL);
	    
	    driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	    driver.findElement(By.className("user_password")).sendKeys(PASSWORD);
	    driver.findElement(By.id("submitButton")).click();
	    
	    //navigate to organization module
	    driver.findElement(By.linkText("Organizations")).click();
	    
	    //create organization module
	    driver.findElement(By.linkText("/img[@title='Create Organization...']")).click();
	    
	    //enter all the details
	    driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
	    driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	    
	    //logout
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dvHeaderText")));
	    
	 // Hover over the user icon
        Actions act = new Actions(driver);
        act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
        
    
        WebElement signOut = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out")));
        signOut.click();
  

        driver.quit();
        
        

	}
}
	    
