package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_With_ActionClass {

	public static void main(String []args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//Create an object of Actions class
		Actions action =new Actions(driver);
		//move to element
		WebElement computers=driver.findElement(By.xpath("//ancestor::ul[@class='top-menu']//descendant::a[contains(text(),'Computers')]"));
		action.moveToElement(computers).build().perform();
		
		WebElement desktop=driver.findElement(By.xpath("//ancestor::ul[@class='top-menu']//descendant::a[contains(text(),'Desktops')]"));
		action.moveToElement(desktop).click().build().perform();
		
		
	}
}
