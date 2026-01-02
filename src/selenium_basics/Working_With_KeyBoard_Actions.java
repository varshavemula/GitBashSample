package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_With_KeyBoard_Actions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		Actions action=new Actions(driver);
		//sendkeys
		WebElement searchFieldText=driver.findElement(By.id("small-searchterms"));
	//	action.moveToElement(searchFieldText).click().sendKeys("Mobiles").perform();
		
		//keydown and keyup
		action.moveToElement(searchFieldText).click()
		.keyDown(Keys.SHIFT).sendKeys("Mobiles").keyUp(Keys.SHIFT).perform();
		Thread.sleep(1000);
		driver.quit();
		
	}
}
