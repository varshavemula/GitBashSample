package selenium_basics;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_With_MultipleWondows {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
	//	driver.get("https://demoqa.com/");
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.manage().window().maximize();
		//Thread.sleep(1000);
		  
		//identify the parent window
		String parentWindow=driver.getWindowHandle();
		System.out.println(parentWindow);
		Thread.sleep(1000);
		//Execute the functionality which will open child window
	//	driver.findElement(By.xpath("//ancestor::div[@class='home-banner']//descendant::a[@target='_blank']")).click();
		driver.findElement(By.id("newWindowsBtn")).click();
		
		//identify the child windows
		Set<String> childWindows=driver.getWindowHandles();
		System.out.println(childWindows);
		
		//iterate on the set of child windows using switchto method
		for(String window:childWindows)
		{
			//switching to child window using switchto method
			driver.switchTo().window(window);
			String title=driver.getTitle();
			System.out.println(title);
		}
		driver.switchTo().window(parentWindow);
		
	   Thread.sleep(1000);
	   driver.quit();
	}

}
