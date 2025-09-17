package automation;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;

public class Baseclass {
	
	
	
	@Parameters({"url"})
	@org.testng.annotations.BeforeTest(groups = {"smoke"})
	public  void beforetest(String url)
	{
		
	 System.out.println("i am login with the url" + ":" + url);//login
	             
		
		
		
	}
	
	

	
	@org.testng.annotations.AfterTest(groups = {"smoke"})
	public void aftertest()
	{
		System.out.println("logout the application");//quit 
}
	
}

	