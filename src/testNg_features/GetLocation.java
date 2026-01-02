package testNg_features;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetLocation {

	@Test
	public void getLocation()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Point p=driver.findElement(By.id("Email")).getLocation();
		int x=p.getX();
		int y=p.getY();
		System.out.println("Horizontal: "+x+" Vertical: "+y);
		Point q=driver.findElement(By.id("Password")).getLocation();
		int horizontal=p.getX();
		int vertical=p.getY();
		System.out.println("Horizontal: "+horizontal+" Vertical: "+vertical);
		Assert.assertEquals(horizontal, x);
		
		
		
	}
}
