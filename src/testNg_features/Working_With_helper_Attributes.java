package testNg_features;

import org.testng.annotations.Test;

public class Working_With_helper_Attributes {

	@Test(priority=2)
	public void LoginTest()
	{
		System.out.println("Executing login test");
	}
	
	@Test(priority=3)
	public void SearchTest()
	{
		System.out.println("Executing search test");
	}
	
	@Test(priority = 1)
	public void registerTest()
	{
		System.out.println("Executing register test");
	}
	
	@Test(invocationCount=3,threadPoolSize=2)
	public void subscribeTest()
	{
		System.out.println("Executing subscribe test");
	}
}
