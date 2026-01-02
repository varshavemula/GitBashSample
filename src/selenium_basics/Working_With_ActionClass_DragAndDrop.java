package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_With_ActionClass_DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://devivaraprasaddulla.github.io/DragAndDrop/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		Actions action=new Actions(driver);
		//source Element
		WebElement item1=driver.findElement(By.id("item-1"));
		WebElement drop1=driver.findElement(By.xpath("//div[contains(text(),'Drop here')]"));
		action.dragAndDrop(item1, drop1).perform();
	//	action.clickAndHold(item1).moveToElement(drop1).click().perform();
	}

}
