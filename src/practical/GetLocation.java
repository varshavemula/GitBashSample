package practical;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetLocation {

	@Test
	public void getLocation()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//p[contains(text(),'UI Testing Concepts')]")).click();

	    WebElement	ele=driver.findElement(By.xpath("//input[@id='name']"));
	    Point size= ele.getLocation();
	    int x=size.getX();
	    int y=size.getY();
	    System.out.println("x: "+x+" y: "+y);
	    
	    Point p= driver.findElement(By.id("email")).getLocation();
	    int horizantal=p.getX();
	    int vertical=p.getY();
	    System.out.println("x : "+horizantal+" y : "+vertical);
	    driver.quit();
	    
//	    if(x==horizantal)
//	    {
//	    	System.out.println("correctly aligned");
//	    }
//	    else
//	    {
//	    	System.out.println("not aligned properly");
//	    }
	    
	    Assert.assertEquals(horizantal, x,"x axes is equal");
	}
}
