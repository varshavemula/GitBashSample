package practical;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleTest {

	public static void main(String []args)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebElement frame=driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
		driver.switchTo().frame(0);
		driver.findElement(By.id("username")).sendKeys("varsha");
		driver.findElement(By.id("password")).sendKeys("varsha");
		driver.switchTo().defaultContent();
		driver.quit();
		
	}
}
