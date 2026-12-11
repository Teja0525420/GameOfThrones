
package BaseClass;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import org.openqa.selenium.WebDriver;

import GenericUtilities.FileUtility;
import GenericUtilities.UtilityClassObject;
import GenericUtilities.WebDriverUtilities;
import pompages.HomePage;
import pompages.LoginPage;

public class BaseClassUtil {

    public FileUtility fis = new FileUtility();
    public WebDriverUtilities wblib = new WebDriverUtilities();

    UtilityClassObject utilCobj = new UtilityClassObject();

    String path = "./src/test/resources/Addcommondata.Properties";

    private boolean loginCompleted = false;

    @BeforeSuite(alwaysRun = true)
    public void configBS() throws Throwable {
        System.out.println("=== Connected to database ===");
    }

    @Parameters("BROWSER")
    @BeforeClass(alwaysRun = true)
    public void configBC(@Optional("chrome") String BROWSER) throws Throwable {

        String URL = fis.getDataFromPropertyFile(path, "Url");

        wblib.LaunchTheBrowser(BROWSER);

        System.out.println("=== Launched the browser ===");

        wblib.maximizeTheWindow();
        wblib.navigate_Tourl(URL);
    }

    @BeforeMethod(alwaysRun = true)
    public void configBM() throws Throwable {

        loginCompleted = false;

        String USERNAME = fis.getDataFromPropertyFile(path, "Username");
        String PASSWORD = fis.getDataFromPropertyFile(path, "Password");

        if (USERNAME == null || USERNAME.isBlank()
                || PASSWORD == null || PASSWORD.isBlank()) {
            throw new IllegalArgumentException(
                "Username or Password is missing in Properties file");
        }

        LoginPage lp = new LoginPage(UtilityClassObject.getDriver());

        lp.loginToApp(USERNAME, PASSWORD);

        loginCompleted = true;

        System.out.println("==== Login Successful ====");
    }

    @AfterMethod(alwaysRun = true)
    public void configAM() {

        WebDriver driver = UtilityClassObject.getDriver();

        if (loginCompleted && driver != null) {

            HomePage hp = new HomePage(driver);

            hp.logoutApp(driver);

            System.out.println("==== Logged out ====");
        } else {
            System.out.println("==== Logout skipped: Login was not completed ====");
        }

        loginCompleted = false;
    }

    @AfterClass(alwaysRun = true)
    public void configAclass() {

        wblib.quitWindow();

        System.out.println("==== Browser closed ====");
    }

    @AfterSuite(alwaysRun = true)
    public void configAS() throws Throwable {

        System.out.println("==== Connection closed ====");
    }
}
