package practical;

import java.io.File;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FileUpload {

//	@Test
//	public void test()
//	{
//		WebDriver driver=new ChromeDriver();
//		driver.get("https://www.foundit.in/upload");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		String parent=driver.getWindowHandle();
//		driver.findElement(By.xpath("//div[contains(text(),'Upload Resume')]")).click();
//		Set<String> child=driver.getWindowHandles();
//		for(String childwindow:child)
//		{
//			driver.switchTo().window(childwindow);
//			WebElement upload=driver.findElement(By.xpath("//input[@name='file']"));
//			upload.sendKeys("C:\\Users\\varsh\\OneDrive\\Desktop\\varsha_resume.pdf");
//		}
//		
//	}
	
	@Test
	public void uploadFile()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.foundit.in/upload");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.xpath("//div[contains(text(),'Upload Resume')]")).click();
		File f=new File("./FileUpload/Joins.txt");
		String abspath=f.getAbsolutePath();
		driver.findElement(By.xpath("//input[@name='file']")).sendKeys(abspath);
		driver.findElement(By.id("pop_upload")).click();
	}
}
