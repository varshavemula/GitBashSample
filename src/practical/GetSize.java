package practical;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GetSize {
 
//	@Test
//	public void getLocation()
//	{
//		WebDriver driver=new ChromeDriver();
//		driver.get("https://demoapps.qspiders.com/");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.findElement(By.xpath("//p[contains(text(),'UI Testing Concepts')]")).click();
//
//	    WebElement ele=driver.findElement(By.xpath("//input[@id='name']"));
//	    Dimension size= ele.getSize();
//	    int x=size.getHeight();
//	    int y=size.getWidth();
//	    System.out.println("height: "+x+" width: "+y);
//	    
//	    Dimension p= driver.findElement(By.id("email")).getSize();
//	    int horizantal=p.getHeight();
//	    int vertical=p.getWidth();
//	    System.out.println("height : "+horizantal+" width : "+vertical);
//	    driver.quit();
//	    
////	    if(x==horizantal)
////	    {
////	    	System.out.println("correctly aligned");
////	    }
////	    else
////	    {
////	    	System.out.println("not aligned properly");
////	    }
//	    Assert.assertEquals(horizantal, x);
//	    Assert.assertEquals(vertical, y);
//	}
	
	@Test
	public void getRect()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//p[contains(text(),'UI Testing Concepts')]")).click();

	    WebElement	ele=driver.findElement(By.xpath("//input[@id='name']"));
	    Rectangle size= ele.getRect();
	    int height=size.getHeight();
	    int width=size.getWidth();
	    int x=size.getX();
	    int y=size.getY();
	    System.out.println("height: "+height+" width: "+width+" horizontal: "+x+" Vertial: "+y);
	    
	    Rectangle  p= driver.findElement(By.id("email")).getRect();
	    int hei=p.getHeight();
	    int wid=p.getWidth();
	    int horizontal=p.getX();
	    int vertical=p.getY();
	    System.out.println("height : "+hei+" width : "+wid+" horizantal : "+horizontal+" vertical : "+vertical);
	    driver.quit();
	    
//	    if(x==horizontal)
//	    {
//	    	System.out.println("correctly aligned");
//	    }
//	    else
//	    {
//	    	System.out.println("not aligned properly");
//	    }
	    SoftAssert asrt=new SoftAssert();
        asrt.assertEquals(horizontal, x);
        asrt.assertEquals(vertical, y+" x and y are should be same");
        asrt.assertEquals(height, hei);
	    asrt.assertEquals(width, wid);
	    asrt.assertAll();
	}
}
