package selenium_basics;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Working_With_Screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub


		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");	
		
		//Type cast to get the capabilities of takescreenshot interface to the driver instance
		
		//TypeCasting
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		//Temporary Location
		File srcfile=ts.getScreenshotAs(OutputType.FILE);
		
		//Destination File
		File destfile=new File("./Screenshots/HomePage.png");
		FileHandler.copy(srcfile, destfile);
		
		System.out.println("Home page Launched Successfully");

		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		//Temporary Location
		File src=ts.getScreenshotAs(OutputType.FILE);
		//Destination Location
		File dest=new File("./Screenshots/SearchPage.png");
		FileHandler.copy(src, dest);     
		driver.close();
	}

}
