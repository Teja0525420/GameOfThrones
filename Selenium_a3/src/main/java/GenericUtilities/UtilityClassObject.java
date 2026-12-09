package GenericUtilities;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

public class UtilityClassObject {
	
	public static ThreadLocal<WebDriver>driver=new ThreadLocal<WebDriver>();
	public static ThreadLocal<ExtentTest>test=new ThreadLocal<ExtentTest>();
	
	public void setDriver(WebDriver sdriver) {
		driver.set(sdriver);	 
	}
		public WebDriver getDriver() {
			return driver.get();
		}
		
		public void setTest(ExtentTest stest) {
			test.set(stest);	 
		}
			public static ExtentTest getTest() {
				return test.get();
			}
		
	

}
