package testNg_features;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Working_With_Assertions {

	@Test
	public void assertiondemo()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
		//Create obj for softAssert
		SoftAssert asrt=new SoftAssert();
		//Assert for the application launch
		String title=driver.getTitle();
		
		//Assert tool class
		//Assertion for Home Page
	//	Assert.assertEquals(title, "Demo Web Shop");
		asrt.assertEquals(title, "Demo Web Shop");
		
		driver.findElement(By.id("small-searchterms")).sendKeys("computers");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		String value=driver.findElement(By.xpath("//h1[text()='Search']")).getText();
		
		//Assertion for the given search condition
	//	Assert.assertEquals(value,"Search","Computers Search Page was not displayed");
		asrt.assertEquals(value,"Searchhh","Computers Search Page was not displayed");

		driver.quit();
		
		//assert all method is mandatory 
		
		//Record all the validations or assertions
		asrt.assertAll();
	}
}
