package selenium_basics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_With_Alerts {

	public static void main(String []args) throws InterruptedException
	{
//		WebDriver driver=new ChromeDriver();
//		driver.get("https://demowebshop.tricentis.com/");
//		driver.manage().window().maximize();
//		Thread.sleep(2000);
//		
//		//click on search button
//		driver.findElement(By.xpath("//input[@type='submit']")).click();
//		Thread.sleep(2000);
//		//handle the alert
//		Alert ale=driver.switchTo().alert();
//		ale.accept();
//		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
	
		
		//confirmation alert
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/delete_customer.php");
		driver.manage().window().maximize();
		Thread.sleep(2000);  
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(1000);
		driver.switchTo().alert().dismiss();
		Thread.sleep(1000);
		driver.quit();
	}
}
