package testCase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TC1 {

	public WebDriver driver;
	@BeforeTest
	public void launchapplication()
	{
		//Launch application code
		 driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		System.out.println("Execution of Before test case is completed");
	}
	
	@AfterTest
	public void closeapplication()
	{
		//close the application
		driver.quit();
		System.out.println("Execution of after test case is completed");
	}
	@Test
	public void search()
	{
		//search test code
		driver.findElement(By.id("small-searchterms")).sendKeys("Computers");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		System.out.println("Execution of search test case is completed");
	}
	
	@Test
	public void subscribe()
	{
		System.out.println("Execution of subscribe test case is completed");
	}
	
}
