package practical;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Demo1 {

	@Test
	public void demo()
	{
		WebDriver driver =new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebElement we1=	driver.findElement(By.xpath("//button[text()='Add Element']"));
		we1.click();
		
//		WebElement we2=	driver.findElement(By.xpath("//button[text()='Add Element']"));
//		we2.click();
		WebElement we3=	driver.findElement(By.xpath("//button[@class='added-manually']"));
		
		String DeleteButton = we3.getText();
		
		System.out.println(we3.isEnabled());
		
		Assert.assertEquals(DeleteButton, "Deletee");
		we3.click();
		
//	    Boolean flag=we1.isEnabled();
//		Assert.assertTrue(flag);
		
	}
}
