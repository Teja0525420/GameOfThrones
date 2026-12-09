package AdvanceSelenium;

        import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
		import java.util.Properties;


		import org.apache.poi.ss.usermodel.Row;
		import org.apache.poi.ss.usermodel.Sheet;
		import org.apache.poi.ss.usermodel.Workbook;
		import org.apache.poi.ss.usermodel.WorkbookFactory;
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.edge.EdgeDriver;
		import org.openqa.selenium.firefox.FirefoxDriver;
		import org.openqa.selenium.interactions.Actions;
		import org.openqa.selenium.support.ui.ExpectedConditions;
		import org.openqa.selenium.support.ui.WebDriverWait;
		
		public class IntegradedToSelenium {
			public static void main(String[] args) throws IOException {

		
				FileInputStream fis = new FileInputStream("src/test/resources/ReadData.properties");

				//object to access propertie file
				Properties pobj=new Properties();
				pobj.load(fis);
				
				//read data from properties file
				String BROWSER=pobj.getProperty("Browser");
				String URL=pobj.getProperty("url");
				String USERNAME=pobj.getProperty("Username");
				String PASSWORD=pobj.getProperty("password");
				//String EMAIL=pobj.getProperty("email");
				
				//location of file path
				FileInputStream fis1 = new FileInputStream("src/test/resources/orgnames.xlsx");

				//open the workbook in read mode
				Workbook wb=WorkbookFactory.create(fis1);
									
				//get connect with "org"sheet
				Sheet sh=wb.getSheet("org");
						
				Row row=sh.getRow(1);
				
				//reading orgname from excel
				String orgname=row.getCell(2).toString();
				
				
				//launch the browser
				WebDriver driver=null;
				
				if(BROWSER.equals("chrome"))
				{
					driver=new ChromeDriver();
				}
				else if(BROWSER.equals("Edge")) {
					driver=new EdgeDriver();
				}
				else if(BROWSER.equals("FireFox")) {
					driver=new FirefoxDriver();
				}
				else
				{
					driver=new ChromeDriver();
				}
				
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		        driver.manage().window().maximize();
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        driver.get(URL);

		        driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		        driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		        driver.findElement(By.id("submitButton")).click();
				
		        //naviagte to organization module
		        driver.findElement(By.linkText("Organizations")).click();
		        
		        //click on "create organization"
		        driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		        
		        //enter all the deatils and create new organization by clicking save
		        driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
		        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		        
		        //logout of the appln by mouseactions
		        
		        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dvHeaderText")));

		        // Hover over the user icon
		        Actions act = new Actions(driver);
		        act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();

		        // Wait for Sign Out to become clickable, then click
		        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out"))).click();
		       

		        //driver.findElement(By.linkText("Sign Out")).click();

		        driver.quit();
		        

			}

		
		
		
	

}
