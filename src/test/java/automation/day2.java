package automation;

import org.testng.annotations.Test;

public class day2 extends Baseclass {
	@Test(priority = 3 , timeOut = 6000)
	public  void testfive()
	{
		
		System.out.println("test5");//code
	}
	
	@Test(priority = 4)
	public  void testsix()
	{
		
		System.out.println("test6");//code
	}
}
