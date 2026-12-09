package pompages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtilities.WebDriverUtilities;

public class HomePage {

	@FindBy(linkText ="Organizations")
	private WebElement orglink;
	@FindBy(linkText = "Contacts")
	private WebElement contlink;
	@FindBy(linkText = "Opportunities")
	private WebElement opprlink;
	@FindBy(linkText = "Products")
	private WebElement prodlink;
	@FindBy(linkText = "Calendar")
	private WebElement calenlink;
	
    public HomePage(WebDriver driver) {
    	PageFactory.initElements(driver, this);
    	}
    public WebElement getorglink() {
		return orglink;
	}
    public WebElement getcontlink () {
    	return contlink;	
	}
    public WebElement getopprlink() {
    	return opprlink;		
	}
    public WebElement getprodlink() {
    	return prodlink;	
	}
    public WebElement getcalenlink(){
    	return calenlink;	
	}
    public void logoutApp(WebDriver driver) {
    	
    	WebDriverUtilities util=new WebDriverUtilities();
    	util.VisibilityOfElementLocatedExpWait("dvHeaderText");
    	
   	
	}
}
