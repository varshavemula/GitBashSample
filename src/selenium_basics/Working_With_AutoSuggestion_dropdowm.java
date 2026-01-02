package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_With_AutoSuggestion_dropdowm {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
	//	driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/account/login?ret=/");
		Thread.sleep(2000);
		
//		driver.findElement(By.id("small-searchterms")).click();
//		driver.findElement(By.id("small-searchterms")).sendKeys("Compu");
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//a[@id='ui-id-3']")).click();
		
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("pum");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[contains(text(),'pum')])[2]")).click();
		
	}
}
