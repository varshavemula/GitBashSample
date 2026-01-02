package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_With_ShadoeRoot {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[contains(text(),'UI Testing Concepts')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[contains(text(),'Shadow')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[@class='poppins text-[14px]']")).click();
		Thread.sleep(1000);
//		//identify the shadow host
//		SearchContext shadow_host_username=driver.findElement(By.xpath("//form/div//preceding-sibling::div")).getShadowRoot();
//     	shadow_host_username.findElement(By.cssSelector("input[type='text']")).sendKeys("varsha");
		
		
					
//		//shadow host for password
//		SearchContext shadow_host_password=driver.findElement(By.xpath("//form/div[2]")).getShadowRoot();
//		shadow_host_password.findElement(By.cssSelector("input[type='text']")).sendKeys("varsha@123");
		
		//Shadow close
//		WebDriver driver=new ChromeDriver();
     	driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
//     	driver.manage().window().maximize();
//		Thread.sleep(2000);
		
//		//Login attached text
		driver.findElement(By.xpath("//h1[text()='Login']")).click();
//		
		Actions action=new Actions(driver);		
		action.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("Varsha").perform();
	//	action.sendKeys(Keys.TAB).perform();													
//		Thread.sleep(1000);
//		action.sendKeys(Keys.TAB).sendKeys("Varsha").perform();
	}
}
