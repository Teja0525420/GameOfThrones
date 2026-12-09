package Vtiger;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseClass.BaseClassUtil;
import GenericUtilities.ActionUtility;
import GenericUtilities.FileUtility;
import GenericUtilities.JavaUtility;
import GenericUtilities.RetryAnalizer;
import GenericUtilities.UtilityClassObject;
import pompages.HomePage;
import pompages.OrganizationPgae;
@Listeners(GenericUtilities.ListenerImplementation.class)
public class createOrgWithNameTest extends BaseClassUtil {
	
	@Test
	//(retryAnalyzer=GenericUtilities.RetryAnalizer.class)
	public void WithOrgName() throws Throwable 
	{
		//navigate to organization
		FileUtility util=new FileUtility();
		UtilityClassObject utilCobj=new UtilityClassObject();
		
		HomePage ntf=new HomePage(utilCobj.getDriver());
		ActionUtility act=new ActionUtility();
		act.ActionUtils(utilCobj.getDriver());
		
		//WebElement targetLink=ntf.getOrglink();
		act.clickElement(ntf.getorglink());
				
		//click on new organiztion
		JavaUtility ju=new JavaUtility();
		int randomint=ju.randomNumber();
		String path="C:/Users/Mallagoni samiksha/OneDrive/Desktop/orgnames.xlsx";
		String orgname=util.getDataFromExcelFile(path, "org", 2, 2)+randomint+"";
		OrganizationPgae orgpage=new OrganizationPgae(utilCobj.getDriver());
		act.clickElement(orgpage.getnewOrg());
		orgpage.getaccElementField(orgname);
		
		
		act.clickElement(orgpage.getsaveOrg());
	}

}


