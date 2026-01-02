package testNg_features;

import org.testng.annotations.Test;

public class Working_With_Groups1 {

	@Test(groups="SmokeTest")
	public void AddtoCart()
	{
		System.out.println("Executing add to cart test");
	}
	
	@Test(groups="SmokeTest")
	public void subscribeTest()
	{
		System.out.println("Executing subscribe test");
	}
	
	@Test
	public void voteTest()
	{
		System.out.println("Executing vote Test");
	}
}
