package testCase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class SubScribeTest {

	@Test
	public void SubscribeTest()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Reporter.log("Application Launched Successfully"); 
		driver.findElement(By.id("newsletter-email")).sendKeys("varsha@gmail.com");
		driver.findElement(By.id("newsletter-subscribe-button")).click();
		Reporter.log("Subscribe Test Case completed");
		//)
	}
}
