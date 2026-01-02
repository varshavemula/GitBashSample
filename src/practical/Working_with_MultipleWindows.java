package practical;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Working_with_MultipleWindows {

	public static void main(String []args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
    	driver.manage().window().maximize();
    	Thread.sleep(2000);
    	Actions action=new Actions(driver);
    
    	
    	//identify parent window
    	String parent=driver.getWindowHandle();
    	System.out.println(parent);
    	Thread.sleep(2000);
    	
    	WebElement facebook=driver.findElement(By.xpath("//a[text()='Facebook']"));
    	
    	//execute the functionality to go to child window
    	action.scrollToElement(facebook);
    	Thread.sleep(2000);
    	facebook.click();
    	Thread.sleep(3000);
    	
    	//identify the child window
    	Set<String> child=driver.getWindowHandles();
    	System.out.println(child);
    	
    	System.out.println(child.size());
    	
    	//switch to child window
    	for(String window:child)
    	{
    		
    		driver.switchTo().window(window);
    		//Thread.sleep(3000);
    		//System.out.println(driver.getTitle());
    	if(driver.getTitle().contains("Facebook"))
    	{
    		Thread.sleep(2000);
    		driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("varshagowda538@gmail.com");
    		Thread.sleep(2000);
    		driver.close();
    	}
    	else
    	{
    		System.out.println("Title not found");
    	}
    	}
    	driver.switchTo().window(parent);
    	Thread.sleep(2000);
    	driver.findElement(By.id("small-searchterms")).sendKeys("Mobiles");
    	driver.findElement(By.xpath("//input[@type='submit']")).click();
    	Thread.sleep(1000);
    	driver.quit();
	}

}
