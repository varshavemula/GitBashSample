package practical;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class JavascriptPopUp {

//	@Test
//	public void jsPopUps() throws InterruptedException
//	{
//		WebDriver driver=new ChromeDriver();
//		driver.get("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.findElement(By.xpath("//input[@value='false']")).click();
//		driver.findElement(By.id("deleteButton")).click();
//		Alert ale=driver.switchTo().alert();
//		Thread.sleep(2000);
//		ale.sendKeys("Not Required");
//		ale.accept();
//		
//	}
	
	@Test
	public void jsPopUps() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://letcode.in/alert");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.id("prompt")).click();
		Thread.sleep(2000);
		Alert ale=driver.switchTo().alert();
		Thread.sleep(2000);
		ale.sendKeys("Not Required");
		ale.accept();
		
	}
}
