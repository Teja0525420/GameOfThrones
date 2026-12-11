package BaseClass;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import GenericUtilities.FileUtility;
import GenericUtilities.UtilityClassObject;
import GenericUtilities.WebDriverUtilities;
import pompages.HomePage;
import pompages.LoginPage;

public class BaseClassUtil {

    public FileUtility fis = new FileUtility();
    public WebDriverUtilities wblib = new WebDriverUtilities();
    UtilityClassObject utilCobj = new UtilityClassObject();

    // Update this path if you copy Addcommondata.Properties into src/test/resources
    String path = "./src/test/resources/Addcommondata.Properties";

    // Before Suite
    @BeforeSuite(alwaysRun = true)
    public void configBS() throws Throwable {
        System.out.println("=== Connected to database ===");
    }

    // Before Class
    @Parameters("BROWSER")
    @BeforeClass(alwaysRun = true)
    public void configBC(@Optional("chrome") String BROWSER) throws Throwable {
        String URL = fis.getDataFromPropertyFile(path, "Url");

        wblib.LaunchTheBrowser(BROWSER);
        System.out.println("=== Launched the browser ===");

        wblib.maximizeTheWindow();
        wblib.navigate_Tourl(URL);
    }

    // Before Method
    @BeforeMethod(alwaysRun = true)
    public void configBM() throws Throwable {
        String USERNAME = fis.getDataFromPropertyFile(path, "Username");
        String PASSWORD = fis.getDataFromPropertyFile(path, "Password");

        LoginPage lp = new LoginPage(UtilityClassObject.getDriver());
        lp.loginToApp(USERNAME, PASSWORD);
    }

    // After Method
    @AfterMethod(alwaysRun = true)
    public void configAM() {
        HomePage hp = new HomePage(UtilityClassObject.getDriver());
        hp.logoutApp(UtilityClassObject.getDriver());
        System.out.println("==== Logged out ====");
    }

    // After Class
    @AfterClass(alwaysRun = true)
    public void configAclass() {
        wblib.quitWindow();
        System.out.println("==== Browser closed ====");
    }

    // After Suite
    @AfterSuite(alwaysRun = true)
    public void configAS() throws Throwable {
        System.out.println("==== Connection closed ====");
    }
}