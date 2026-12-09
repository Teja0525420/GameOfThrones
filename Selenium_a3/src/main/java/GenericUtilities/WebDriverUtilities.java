package GenericUtilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtilities {
	
	
	//launch the Browser
	UtilityClassObject utilcObj=new UtilityClassObject();
	
	public WebDriver LaunchTheBrowser(String browser) {
		WebDriver driver=null;
		if(browser.equals("chrome"))
			driver=new ChromeDriver();
		else if(browser.equals("edge"))
			driver=new EdgeDriver();
		else if(browser.equals("firefox"))
			driver=new FirefoxDriver();
		else
			driver=new ChromeDriver();
		
		utilcObj.setDriver(driver);
		
		return utilcObj.getDriver();
	}
	   
		//maximize the Window
		public void maximizeTheWindow() {
			utilcObj.getDriver().manage().window().maximize();
		}
		// Navigate to an application
		public void navigateToAppln(String url) {
			utilcObj.getDriver().get(url);
		}
		
		// fetch the title
		public String fetchTheTitle() {
			String title = utilcObj.getDriver().getTitle();
			return title;
		}
		
		//fetch the currentUrl
		public String fetchTheCurrenturl() {
			return utilcObj.getDriver().getTitle();
		}
		//minimize the window
		public void minimizeTheWindow() {
			utilcObj.getDriver().manage().window().minimize();
		}
		
		//full screen the window
		public void fullscreenTheWindow() {
			utilcObj.getDriver().manage().window().fullscreen();
		}
		//fetch the window position
		public void fetchWindowPosition() {
			utilcObj.getDriver().manage().window().getPosition();
		}
		
		//fetch the window size
		public void setWindowSize(int width,int height) {
			utilcObj.getDriver().manage().window().setSize(new Dimension(width,height));
		}
		
		//set the window position
		public void setWindowPosition(int x,int y) {
			utilcObj.getDriver().manage().window().setPosition(new Point(x,y));
		}
		
		//navigate new web page
		public void navigate_ToStringurl(String url) {
			utilcObj.getDriver().navigate().to(url);
		}
		//navigate new web page
				//
				public void navigate_Tourl(String url) throws MalformedURLException {
					utilcObj.getDriver().navigate().to(new URL(url));
		
		}
		//navigate the next page
				public void navigateToNextWP() {
					utilcObj.getDriver().navigate().forward();
				}
				
		//navigate the previous web page
		public void navigateTOPreviousWP() {
			utilcObj.getDriver().navigate().back();
		}
		//Refresh the web page
		public void reloadThewebPage() {
			utilcObj.getDriver().navigate().refresh();
		}
		//close the browser
		public void closeTheBrowser() {
			utilcObj.getDriver().close();
		
		}
		//fetch the single window id
		public String fetchTheWindow() {
			String wid=utilcObj.getDriver().getWindowHandle();
			return wid;
		}
		
		//fetch the all window ids
		public Set<String> fetchAllWindow(){
			Set<String> wids =utilcObj.getDriver().getWindowHandles();
			return wids;
		}
		//shift the cursor to chid window
		public void switchToWindow(String wid) {
			utilcObj.getDriver().switchTo().window(wid);
		}

		public void quitWindow() {
			utilcObj.getDriver().quit();
			
		}
		//exp wait
		WebDriverWait wait=new WebDriverWait(utilcObj.getDriver(), Duration.ofSeconds(10));
		public void elementToClickableExplicitwait(WebElement element) {
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
		//exp wait for visible
		public void VisibilityOfElementLocatedExpWait(String path) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className(path)));
			
		}
}