package testNg_features;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Working_With_DataProvider_DWS {

	@DataProvider(name="Searchtext")
	public Object[][] searchtest()
	{
		Object[][] obj=new Object[2][2];
		obj[0][0]="https://demowebshop.tricentis.com/";
		obj[0][1]="Computers";
		
		obj[1][0]="https://demowebshop.tricentis.com/";
		obj[1][1]="mobiles";
		return obj;
	}
	
	@Test(dataProvider="Searchtext")
	public void search(String url,String text)  
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		driver.findElement(By.id("small-searchterms")).sendKeys(text);
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		driver.close();
	}
}
