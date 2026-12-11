package AdvanceSelenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class CreateOrgTest {

    @Test
    public void creteOrgTest(XmlTest test) throws IOException {
        Properties prop = new Properties();
        try (FileInputStream propFis = new FileInputStream("./src/test/resources/Addcommondata.Properties")) {
            prop.load(propFis);
        } catch (IOException ignored) {
            // Fall back to XmlTest or System properties if property file is not present
        }

        String browser = firstNonBlank(
            test != null ? test.getParameter("Browser") : null,
            test != null ? test.getParameter("BROWSER") : null,
            System.getProperty("BROWSER"),
            prop.getProperty("Browser"),
            prop.getProperty("BROWSER"),
            "chrome"
        );

        String url = firstNonBlank(
            test != null ? test.getParameter("Url") : null,
            test != null ? test.getParameter("url") : null,
            System.getProperty("Url"),
            prop.getProperty("Url"),
            prop.getProperty("url")
        );

        String username = firstNonBlank(
            test != null ? test.getParameter("username") : null,
            test != null ? test.getParameter("Username") : null,
            System.getProperty("username"),
            prop.getProperty("username"),
            prop.getProperty("Username")
        );

        String password = firstNonBlank(
            test != null ? test.getParameter("password") : null,
            test != null ? test.getParameter("Password") : null,
            System.getProperty("password"),
            prop.getProperty("password"),
            prop.getProperty("Password")
        );

        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("Url is missing in XmlTest, System properties, and Addcommondata.Properties.");
        }
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("username is missing in XmlTest, System properties, and Addcommondata.Properties.");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("password is missing in XmlTest, System properties, and Addcommondata.Properties.");
        }

        String orgname;
        try (FileInputStream fis1 = new FileInputStream("./src/test/resources/orgnames.xlsx");
             Workbook wb = WorkbookFactory.create(fis1)) {
            Sheet sh = wb.getSheet("org");
            if (sh == null) {
                throw new IllegalStateException("Sheet 'org' not found in ./src/test/resources/orgnames.xlsx");
            }
            Row r = sh.getRow(1);
            Cell c = (r != null) ? r.getCell(1) : null;
            DataFormatter formatter = new DataFormatter();
            String baseOrgName = (c != null) ? formatter.formatCellValue(c).trim() : "";
            if (baseOrgName.isEmpty()) {
                throw new IllegalStateException("Organization name at row 1, col 1 is empty in sheet 'org'.");
            }
            int randomNum = new Random().nextInt(9000) + 1000;
            orgname = baseOrgName + "_" + randomNum;
        }

        WebDriver driver = createDriver(browser);

        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.get(url);

            driver.findElement(By.name("user_name")).sendKeys(username);
            driver.findElement(By.name("user_password")).sendKeys(password);
            WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("submitButton")));
            submitBtn.click();

            driver.findElement(By.linkText("Organizations")).click();
            driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

            driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
            driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

            try {
                Alert alert = driver.switchTo().alert();
                String alertText = alert.getText();
                alert.accept();
                Assert.fail("Unexpected alert after saving organization: " + alertText);
            } catch (NoAlertPresentException ignored) {
                // Expected path when organization name is unique
            }

            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dvHeaderText")));
            } catch (UnhandledAlertException ex) {
                Alert alert = driver.switchTo().alert();
                String alertText = alert.getText();
                alert.accept();
                Assert.fail("Unexpected alert while waiting for organization header: " + alertText);
            }

            Actions act = new Actions(driver);
            act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();

            WebElement signOut = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out")));
            signOut.click();
        } finally {
            driver.quit();
        }
    }

    private WebDriver createDriver(String browser) {
        if (browser.equalsIgnoreCase("firefox")) {
            return new FirefoxDriver();
        }
        if (browser.equalsIgnoreCase("edge") || browser.equalsIgnoreCase("edgedriver")) {
            return new EdgeDriver();
        }
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        return new ChromeDriver(options);
    }

    private String firstNonBlank(String... values) {
        if (values == null) {
            return null;
        }
        for (String v : values) {
            if (v != null && !v.isBlank()) {
                return v.trim();
            }
        }
        return null;
    }
}