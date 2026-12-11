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
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class CreateOrgTest {

    @Test
    public void creteOrgTest(XmlTest test) throws IOException {
        String browser = test.getParameter("Browser");
        if (browser == null || browser.isBlank()) {
            browser = test.getParameter("BROWSER");
        }
        if (browser == null || browser.isBlank()) {
            browser = System.getProperty("BROWSER", "chrome");
        }

        String url = test.getParameter("Url");
        String username = test.getParameter("username");
        String password = test.getParameter("password");

        // Copy orgnames.xlsx into src/test/resources/ and commit it to Git
        FileInputStream fis1 = new FileInputStream("./src/test/resources/orgnames.xlsx");
        Workbook wb = WorkbookFactory.create(fis1);
        Sheet sh = wb.getSheet("org");
        Row r = sh.getRow(1);
        String orgname = r.getCell(1).toString();
        wb.close();
        fis1.close();

        WebDriver driver;
        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge") || browser.equalsIgnoreCase("edgedriver")) {
            driver = new EdgeDriver();
        } else {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            driver = new ChromeDriver(options);
        }

        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            if (url != null && !url.isBlank()) {
                driver.get(url);
            }

            if (username != null) {
                driver.findElement(By.name("user_name")).sendKeys(username);
            }
            if (password != null) {
                driver.findElement(By.className("user_password")).sendKeys(password);
            }
            driver.findElement(By.id("submitButton")).click();

            driver.findElement(By.linkText("Organizations")).click();
            driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

            driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
            driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dvHeaderText")));

            Actions act = new Actions(driver);
            act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();

            WebElement signOut = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out")));
            signOut.click();
        } finally {
            driver.quit();
        }
    }
}