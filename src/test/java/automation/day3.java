package automation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class day3 extends Baseclass {
	@Test
	(priority = 3)
	public  void testseven()
	{
		
		System.out.println("test7");//code
		Assert.assertTrue(true);
	}
	
	@Test
	(priority = 4 , enabled = false)//skip
	public  void testeight()
	{
		
		System.out.println("test8");//code
	}
}
