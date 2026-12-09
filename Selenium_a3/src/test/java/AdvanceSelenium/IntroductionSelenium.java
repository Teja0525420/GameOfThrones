package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class IntroductionSelenium {
	public static void main(String []args) throws IOException, InterruptedException {
	
		//set xcel path location
		FileInputStream fis = new FileInputStream("C:\\Users\\Mallagoni samiksha\\OneDrive\\Desktop\\commondata.properties");

	   Properties pobj=new Properties();
	   pobj.load(fis);
	   
	   String Browser=pobj.getProperty("Browser");
	   String Url=pobj.getProperty("Url");
	   String username=pobj.getProperty("username");
	   String Email=pobj.getProperty("email");
	   
	   WebDriver driver=null;
	   if (Browser.equals("Chrome")) {
		driver=new ChromeDriver();
	   }
		else if (Browser.equals("Edge")) {
	    driver=new ChromeDriver();
		}
		else if (Browser.equals("Firefox")) {
		driver=new FirefoxDriver();
		}
				
		else {
		driver=new ChromeDriver();
	
	}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		//WebDriver wait= new WebDriver(Duration.ofSeconds(10));
		
		driver.get(Url);
		Thread.sleep(3000);
	
		driver.findElement(By.id("name")).sendKeys(username);
		Thread.sleep(3000);
		driver.findElement(By.id("email")).sendKeys(Email);
		
		driver.quit();
	}
		

}
