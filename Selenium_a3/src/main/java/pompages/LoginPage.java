package pompages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//declaration
	@FindBy(name="user_name")
	private WebElement usernameEle;
	
	@FindBy(name="user_password")
	private WebElement passwordEle;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;
 
	//initialization
	public LoginPage (WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	//utilzation
	public WebElement getusernameEle() {
		return usernameEle;
	}
		
	public WebElement getpasswordEle() {
		return passwordEle;		
	}
	public WebElement loginBtn() {
		return loginBtn;
		
	}

public void loginToApp(String USERNAME, String PASSWORD) {

    if (USERNAME == null || PASSWORD == null) {
        throw new IllegalArgumentException(
            "Username or Password cannot be null");
    }

    usernameEle.sendKeys(USERNAME);
    passwordEle.sendKeys(PASSWORD);
    loginBtn.click();
}

	
	
	
}
	

	
