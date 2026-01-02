package selenium_basics;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Working_With_ScreenshotOnWebElement {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub


		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");	
		WebElement searchtxt=driver.findElement(By.id("small-searchterms"));
		searchtxt.sendKeys("mobiles");
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=searchtxt.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshots/Searchtext.png");
		FileHandler.copy(src, dest);
		
		WebElement searchbtn=driver.findElement(By.xpath("//input[@type='submit']"));
		//searchbtn.click();
		File srcfile=searchbtn.getScreenshotAs(OutputType.FILE);
		File destfile=new File("./Screenshots/Searchbtn.png");
		FileHandler.copy(srcfile, destfile);
		System.out.println("screenshot successfull");
		driver.quit();
	
	}

}
