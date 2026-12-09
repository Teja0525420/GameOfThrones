package GenericUtilities;


import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;  

public class DataRangeTest {
    public static void main(String[] args) throws Exception {
    	//launch browser
        WebDriver driver = new ChromeDriver();
        //waiting in seconds
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //fetch the link
        driver.get("https://testautomationpractice.blogspot.com/");
         
        //finding elements
        driver.findElement(By.id("name")).sendKeys("ravi");
        driver.findElement(By.id("email")).sendKeys("mallagoniravitejagoud@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("9392823937");
        driver.findElement(By.id("textarea")).sendKeys("9-1-40/4");
        
        driver.findElement(By.id("male")).click();
        driver.findElement(By.id("monday")).click();
        
        Select countryselect = new Select(driver.findElement(By.id("country")));
        countryselect.selectByVisibleText("India");

        Select colourselect = new Select(driver.findElement(By.id("colors")));
        colourselect.selectByVisibleText("Blue");
        
        Select animalselect = new Select(driver.findElement(By.id("animals")));
        animalselect.selectByVisibleText("Deer");
        
        WebElement datePicker1 = driver.findElement(By.id("datepicker"));
        datePicker1.sendKeys("11/09/2026");
        datePicker1.sendKeys(Keys.ENTER);

        WebElement datePicker2 = driver.findElement(By.id("txtDate"));
        //datePicker2.sendKeys("09/11/2026");
        datePicker2.click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='15']"))).click();
        //date input
        WebElement startDateInput = driver.findElement(By.id("start-date"));
        startDateInput.clear();
        startDateInput.sendKeys("09-11-2026");

        WebElement endDateInput = driver.findElement(By.id("end-date"));
        endDateInput.clear();
        endDateInput.sendKeys("11-11-2026");

        WebElement submitButton = driver.findElement(By.xpath("//button[text()='Submit']"));
        submitButton.click();
        
        WebElement resultMessage = driver.findElement(By.id("result"));
        System.out.println("Result displayed on page: " + resultMessage.getText());
      
        //upload files
        WebElement singleFileUpload = driver.findElement(By.id("singleFileInput"));
        singleFileUpload.sendKeys("C:\\Users\\Mallagoni samiksha\\OneDrive\\Desktop\\hii.txt");
        driver.findElement(By.xpath("//button[text()='Upload Single File']")).click();
        
       
        WebElement multipleFileupload= driver.findElement(By.id("multipleFilesInput"));
        multipleFileupload.sendKeys("C:\\Users\\Mallagoni samiksha\\OneDrive\\Desktop\\hii.txt\nC:\\Users\\Mallagoni samiksha\\OneDrive\\Desktop\\pubg.txt");
        driver.findElement(By.xpath("//button[text()='Upload Multiple Files']")).click();
        Thread.sleep(3000);

        driver.findElement(By.xpath("//button[text()='Simple Alert']")).click();
        Alert simpleAlert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("simple alert text:"+ simpleAlert.getText());
        simpleAlert.accept();
        driver.quit();
    }
}