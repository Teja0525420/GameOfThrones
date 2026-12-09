package pompages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPgae {
	@FindBy(xpath = "//img[@title=\'Create Organization...']")
	private WebElement newOrg;
	
	@FindBy(xpath ="//input[@name='accountname']")
	private WebElement accElementField;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveOrg;
	
	public OrganizationPgae (WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	public WebElement getnewOrg() {
		return newOrg;	
	}
	
	public WebElement getaccElementField() {
		return accElementField;		
	}
	
	public WebElement getsaveOrg() {
		return saveOrg;		
	}
	public void getaccElementField(String orgname) {
		accElementField.sendKeys(orgname);
		
	}

}
