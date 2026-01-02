package practical;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CalendarPopUp {

	@Test
	public void test() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.timeanddate.com/date/duration.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.xpath("//button[@class='btn-datepicker']")).click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//a[text()='December']//ancestor::div[@class='calpopup__selector']//descendant::a[text()='16']")).click();
		driver.findElement(By.xpath("//a[@class='prev']")).click();
	 // System.out.println(driver.findElement(By.xpath("//a[@class='picked-month']")).getText());	
		driver.findElement(By.xpath("//a[@class='picked-month']")).click();
		driver.findElement(By.xpath("//a[text()='May']")).click();
		List<WebElement> dates=driver.findElements(By.xpath("//ancestor::table[@class='calendar']/descendant::a"));
		for(WebElement date: dates)
		{
			System.out.println(date.getText());
		}
		
		System.out.println();
	}
}
