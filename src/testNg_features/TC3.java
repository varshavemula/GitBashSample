package testNg_features;

import org.testng.annotations.Test;

public class TC3 {

	@Test(dataProvider="TestData",dataProviderClass=Working_With_DataProvider.class)
	public void tc3(String Firstname,String Lastname)
	{
		System.out.println(Firstname);
		System.out.println(Lastname);
	}
}
