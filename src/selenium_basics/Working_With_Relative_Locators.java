package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Working_With_Relative_Locators {

	public static void main(String []args) throws InterruptedException
	{
		//Launch a Chrome Browser
				WebDriver driver=new ChromeDriver();
				
		//Navigate to URL 
			driver.get("https://demowebshop.tricentis.com/");

			driver.manage().window().maximize();
			Thread.sleep(2000);
				
		//Search field Text box
			driver.findElement(RelativeLocator.with(By.tagName("input"))
			.toLeftOf(By.xpath("//input[@type='submit']"))).sendKeys("mobiles");
		//click on Search button	
		//	driver.findElement(RelativeLocator.with(By.className("button-1 search-box-button"))
			//	.toRightOf(By.xpath("(//input[@type='text'])[1]"))).click();
			driver.findElement(RelativeLocator.with(By.tagName("input"))
				.toRightOf(By.xpath("(//input[@type='text'])[1]"))).click();
	  // select excellent radio button
		//	driver.findElement(RelativeLocator.with(By.name("pollanswers-1"))
		//			.above(By.xpath("//label[@for='pollanswers-2']"))).click();
		//select good radio button
		//driver.findElement(RelativeLocator.with(By.name("pollanswers-1")).below(By.id("pollanswers-1"))).click();
		
		//click on vote
	//	driver.findElement(RelativeLocator.with(By.tagName("a")).near(By.linkText("Log in"))).click();
			
	}
}
