package AdvanceSelenium;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReadDataFromXml {

	@Test
	public void readDataFromXml(XmlTest test)
	{
	
		
	String BROWSER=test.getParameter("browser");
	String URL=test.getParameter("url")	;
	String USERNAME= test.getParameter("username");
	String PASSWORD=test.getParameter("password");
	
	System.out.println("Chrome");
	System.out.println("http://49.249.29.4:8888");
	System.out.println("admin");
	System.out.println("admin");
		//System.out.println("BROWSER"+"\t" +"URL"+"\t"+"USERNAME"+"\t" +"PASSWORD");
	}

}
