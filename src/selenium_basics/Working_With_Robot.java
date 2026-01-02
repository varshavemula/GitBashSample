package selenium_basics;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Working_With_Robot {

	@Test
	public void robotClass() throws AWTException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//div[text()='From']")).click();
		Robot rb= new Robot();
		rb.keyPress(KeyEvent.VK_H);
		rb.keyRelease(KeyEvent.VK_H);
		rb.keyPress(KeyEvent.VK_Y);
		rb.keyRelease(KeyEvent.VK_Y);
		rb.keyPress(KeyEvent.VK_D);
		rb.keyRelease(KeyEvent.VK_D);
		driver.findElement(By.xpath("//div[text()='Hyderabad' and @role='heading']")).click();
		//rb.keyPress(KeyEvent.VK_TAB);
		//rb.keyRelease(KeyEvent.VK_TAB);
		rb.keyPress(KeyEvent.VK_B);
		rb.keyRelease(KeyEvent.VK_B);
		rb.keyPress(KeyEvent.VK_A);
		rb.keyRelease(KeyEvent.VK_A);
		driver.findElement(By.xpath("//div[text()='Bangalore' and @role='heading']")).click();
	}
}
