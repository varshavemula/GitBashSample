package testNg_features;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {

	@Test
	public void demo()//Test Case
	{
		//Test steps
		System.out.println("Welcome to TestNg");
	}
	
	@Test
	public void RegisterTest()
	{
		System.out.println("Executing Register Test Case");
	}
	
	@Test
	public void LoginTest()
	{
		System.out.println("Executing Login Test Case");
	}
	
	@Test
	public void SearchTest()
	{
		System.out.println("Executing Search Test Case");
	}
}
