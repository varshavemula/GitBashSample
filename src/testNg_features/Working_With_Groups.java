package testNg_features;

import org.testng.annotations.Test;

public class Working_With_Groups {

	@Test(groups="SmokeTest")
	public void LoginTest()
	{
		System.out.println("Executing login test");
	}
	
	@Test(groups="SmokeTest")
	public void RegisterTest()
	{
		System.out.println("Executing register test");
	}
	
	@Test
	public void SearchTest()
	{
		System.out.println("Executing Search Test");
	}
}
