package automation;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class day1 extends Baseclass {
	
	@Test(priority = 1 , dependsOnMethods = {"testfourth"})
	public  void testthird()
	{
		
		System.out.println("test3");//code
	}
	
	@Test(priority = 2 , dataProvider = "getData")
	public  void testfourth(String a)
	{
		
		System.out.println(a);//code
		

	}
	
	@DataProvider
	public Object[] getData()
	{
		Object[] data = new Object[3];
		data[0]="testA";
		
		data[1]="testB";
		
		data[2]="testC";
		
		
		return data ;
		
	}
	
	
}
