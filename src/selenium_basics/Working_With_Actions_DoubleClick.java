package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_With_Actions_DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("http://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		Actions action=new Actions(driver);
		
	//	WebElement button=driver.findElement(By.xpath("//button[contains(text(),'Double-Click Me To See Alert')]"));
	//	action.doubleClick(button).build().perform();
		
		//context click
		WebElement btn_Rcm=driver.findElement(By.xpath("//span[contains(text(),'right click me')]"));
		action.contextClick(btn_Rcm).build().perform();
		action.moveToElement(driver.findElement(By.xpath("//span[text()='Copy']"))).click().perform();
	}

}
