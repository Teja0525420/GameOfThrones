
package AdvanceSelenium;

import java.io.File;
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

    private static final String PROPERTY_PATH =
            "./src/test/resources/Addcommondata.Properties";

    private static final String EXCEL_PATH =
            "./src/test/resources/orgnames.xlsx";

    @Test
    public void creteOrgTest(XmlTest test) throws IOException {

        WebDriver driver = null;

        System.out.println("creteOrgTest====Execution Started====");

        try {

            // STEP 1: Read properties file

            Properties prop = new Properties();

            File propertyFile = new File(PROPERTY_PATH);

            if (propertyFile.exists()) {

                try (FileInputStream propFis =
                        new FileInputStream(propertyFile)) {

                    prop.load(propFis);
                }
            }

            // STEP 2: Read browser, URL, username and password

            String browser = firstNonBlank(
                    test != null ? test.getParameter("Browser") : null,
                    test != null ? test.getParameter("BROWSER") : null,
                    System.getProperty("Browser"),
                    System.getProperty("BROWSER"),
                    prop.getProperty("Browser"),
                    prop.getProperty("BROWSER"),
                    prop.getProperty("browser"),
                    "chrome"
            );

            String url = firstNonBlank(
                    test != null ? test.getParameter("Url") : null,
                    test != null ? test.getParameter("URL") : null,
                    System.getProperty("Url"),
                    System.getProperty("URL"),
                    prop.getProperty("Url"),
                    prop.getProperty("URL")
            );

            String username = firstNonBlank(
                    test != null ? test.getParameter("Username") : null,
                    test != null ? test.getParameter("username") : null,
                    System.getProperty("Username"),
                    System.getProperty("username"),
                    prop.getProperty("Username"),
                    prop.getProperty("username"),
                    prop.getProperty("USERNAME")
            );

            String password = firstNonBlank(
                    test != null ? test.getParameter("Password") : null,
                    test != null ? test.getParameter("password") : null,
                    System.getProperty("Password"),
                    System.getProperty("password"),
                    prop.getProperty("Password"),
                    prop.getProperty("password"),
                    prop.getProperty("PASSWORD")
            );

            // STEP 3: Validate configuration

            if (url == null) {
                throw new IllegalArgumentException(
                        "Url is missing in Properties file or TestNG XML");
            }

            if (username == null) {
                throw new IllegalArgumentException(
                        "Username is missing in Properties file or TestNG XML");
            }

            if (password == null) {
                throw new IllegalArgumentException(
                        "Password is missing in Properties file or TestNG XML");
            }

            System.out.println("Browser: " + browser);
            System.out.println("URL: " + url);
            System.out.println("Username configuration loaded successfully");

            // STEP 4: Read organization name from Excel

            String orgname;

            try (FileInputStream fis = new FileInputStream(EXCEL_PATH);
                 Workbook wb = WorkbookFactory.create(fis)) {

                Sheet sh = wb.getSheet("org");

                if (sh == null) {
                    throw new IllegalStateException(
                            "Sheet 'org' not found in orgnames.xlsx");
                }

                Row row = sh.getRow(1);

                Cell cell = (row != null) ? row.getCell(1) : null;

                DataFormatter formatter = new DataFormatter();

                String baseOrgName = (cell != null)
                        ? formatter.formatCellValue(cell).trim()
                        : "";

                if (baseOrgName.isEmpty()) {
                    throw new IllegalStateException(
                            "Organization name is empty at row 2, column B");
                }

                int randomNum = new Random().nextInt(9000) + 1000;

                orgname = baseOrgName + "_" + randomNum;
            }

            System.out.println("Organization Name: " + orgname);

            // STEP 5: Launch browser

            driver = createDriver(browser);

            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(5));

            driver.manage().window().maximize();

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(20));

            driver.get(url);

            // STEP 6: Login to application

            WebElement usernameField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.name("user_name")));

            usernameField.sendKeys(username);

            driver.findElement(By.name("user_password"))
                    .sendKeys(password);

            WebElement loginButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.id("submitButton")));

            loginButton.click();

            System.out.println("==== Login Successful ====");

            // STEP 7: Navigate to Organizations

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Organizations"))).click();

            // STEP 8: Click Create Organization

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//img[@title='Create Organization...']")))
                    .click();

            // STEP 9: Enter Organization Name

            WebElement orgField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.name("accountname")));

            orgField.sendKeys(orgname);

            // STEP 10: Save Organization

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@title='Save [Alt+S]']")))
                    .click();

            // STEP 11: Check unexpected alert

            try {

                WebDriverWait alertWait =
                        new WebDriverWait(driver, Duration.ofSeconds(2));

                Alert alert = alertWait.until(
                        ExpectedConditions.alertIsPresent());

                String alertText = alert.getText();

                alert.accept();

                Assert.fail(
                        "Unexpected alert after saving organization: "
                                + alertText);

            } catch (org.openqa.selenium.TimeoutException e) {

                System.out.println("No unexpected alert found.");
            }

            // STEP 12: Verify organization page

            WebElement header = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.className("dvHeaderText")));

            Assert.assertTrue(
                    header.isDisplayed(),
                    "Organization page is not displayed");

            Assert.assertTrue(
                    header.getText().contains(orgname),
                    "Created organization name does not match");

            System.out.println(
                    "==== Organization Created Successfully ====");

            // STEP 13: Logout

            Actions act = new Actions(driver);

            WebElement userIcon = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//img[@src='themes/softed/images/user.PNG']")));

            act.moveToElement(userIcon).perform();

            WebElement signOut = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.linkText("Sign Out")));

            signOut.click();

            System.out.println("==== Logout Successful ====");

            System.out.println("creteOrgTest====Execution Successful====");

        } finally {

            // STEP 14: Close browser

            if (driver != null) {
                driver.quit();
                System.out.println("==== Browser Closed ====");
            }
        }
    }

    // Browser selection

    private WebDriver createDriver(String browser) {

        if (browser.equalsIgnoreCase("firefox")) {

            return new FirefoxDriver();
        }

        if (browser.equalsIgnoreCase("edge")
                || browser.equalsIgnoreCase("edgedriver")) {

            return new EdgeDriver();
        }

        if (browser.equalsIgnoreCase("chrome")
                || browser.equalsIgnoreCase("chromedriver")) {

            ChromeOptions options = new ChromeOptions();

            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");

            return new ChromeDriver(options);
        }

        throw new IllegalArgumentException(
                "Unsupported browser: " + browser);
    }

    // Read first non-empty value

    private String firstNonBlank(String... values) {

        if (values == null) {
            return null;
        }

        for (String value : values) {

            if (value != null && !value.isBlank()) {
                return value.trim();
            }
        }

        return null;
    }
}
