package GenericUtilities;

import java.net.MalformedURLException;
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

public class DriverUtilities {
	
		
		public WebDriver driver = null;

		// Launching the browser
		public WebDriver launchTheBrowser(String browser) {
		    if (browser == null) {
		        driver = new ChromeDriver();
		    } else if (browser.equalsIgnoreCase("chrome")) {
		        driver = new ChromeDriver();
		       
		    } else if (browser.equalsIgnoreCase("edge")) {
		        driver = new EdgeDriver();
		       
		    } else if (browser.equalsIgnoreCase("firefox")) {
		        driver = new FirefoxDriver();
		     
		    } else {
		        driver = new ChromeDriver();
		        
		    }

		    return driver;
		    
		}

		// Maximize the window
		public void maximizeTheWindow() {
			driver.manage().window().maximize();
		}

		// navigate to an application
		public void navigateToApplication(String url) {
			driver.get(url);
		}

		// fetch the Tittle
		public String fetchTheTittle() {
			return driver.getTitle();

		}

		// fetch the page source
		public String fetchThePageSource() {
			return driver.getPageSource();

		}

		// fetch CurrentUrl
		public String fetchCurrenturl() {
			return driver.getCurrentUrl();
		}

		// Minimize the window
		public void minimizeTheWindow() {
			driver.manage().window().minimize();
		}

		// get the fill screen
		public void fullScreen() {
			driver.manage().window().fullscreen();
		}

		// get the size
		public void getSize() {
			driver.manage().window().getSize();
		}

		// set the size
		public void setSize(int width, int height) {
			driver.manage().window().setSize(new Dimension(width, height));
		}

		// get the position
		public void getPosition() {
			driver.manage().window().getPosition();

		}

		// set the position
		public void setPosition(int x, int y) {
			driver.manage().window().setPosition(new Point(x, y));

		}

		// navigate back
		public void navigateback() {
			driver.navigate().back();

		}

		// navigate forward
		public void forward() {
			driver.navigate().forward();

		}

		// navigate to url
		public void navigate_ToUrl(String url) {
			driver.navigate().to(url);
		}
		// navigate to new url

		public void navigate_ToURLUrl(String url) throws MalformedURLException {
			driver.navigate().to(new String(url));
		}

		// navigate refresh
		public void refresh() {
			driver.navigate().refresh();

		}

		// close the browser
		public void closeBrowser() {
			driver.close();
		}
		// quit the browser
		public void quitBrowser() {
			driver.quit();
		}

		// Get Parent Window Id
		public String fetchParentWindowID() {
			return driver.getWindowHandle();
		}

		// Get All Windows Ids
		/*
		 * public Set<String> fetchAllWindowIDs() { return driver.getWindowHandles(); }
		 */

		// SwitchToWindow
		public void SwitchToWindow(String wid) {
			driver.switchTo().window(wid);
		}
			
		public void Implicictwait() {
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			
		}
		public void Explicictwait(WebElement element) {
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15) );
			wait.until(ExpectedConditions.elementToBeClickable(element));
			
			
		}
		
		//fetch the multiple windows by Url of the WebPage
				public void fetchMultipleWindowByUrl(String paritialWindow)
				{
					Set<String> windows=driver.getWindowHandles();
					for (String winds : windows) {
						driver.switchTo().window(winds);
						if(driver.getCurrentUrl().contains(paritialWindow)) {
							driver.switchTo().window(paritialWindow);
							break;
						}
					}
					
				}
				
				//fetch the multiple windows by Title of the WebPage
				public void fetchMultipleWindowByTitle(String paritialWindow)
				{
					Set<String> windows=driver.getWindowHandles();
					for (String winds : windows) {
						driver.switchTo().window(winds);
						if(driver.getTitle().contains(paritialWindow)) {
							driver.switchTo().window(paritialWindow);
							break;
						}
					}
							
				}
				public void Explicictwait1(String path) {
					WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15) );
					wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(path)));
					
					
				}

}
