package practical;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class JavaScriptExecutor {

	WebDriver driver=new ChromeDriver();
	JavascriptExecutor js=(JavascriptExecutor)driver;
//	@Test
//	public void scrollToBottomOfThePage()
//	{
//		
//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		
//		//Scroll down till the bottom of the page
//		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
//	}
	
//	@Test
//	public void scrollTillElement()
//	{
//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
//		WebElement element=driver.findElement(By.xpath("//span[text()='Minimum 40% off | Ironing board & more']/ancestor::div[@class='a-cardui _Zmx1a_fluidQuadImageLabel_3b-Iv']/descendant::span[text()='See more']"));
//		js.executeScript("arguments[0].scrollIntoView()",element);
//	}
	
	//Click on element
//	@Test
//	public void clickOnElement()
//	{
//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
//		WebElement element=driver.findElement(By.xpath("//span[text()='Minimum 40% off | Ironing board & more']/ancestor::div[@class='a-cardui _Zmx1a_fluidQuadImageLabel_3b-Iv']/descendant::span[text()='See more']"));
//		js.executeScript("arguments[0].click()",element);
//	}
	
	//sendKeys
//	@Test
//	public void sendKeys()
//	{
//
//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
//		WebElement element=driver.findElement(By.id("twotabsearchtextbox"));
//		js.executeScript("arguments[0].value=arguments[1]", element,"Mobiles");   	    
//	}
	
	//launch the application
//	@Test
//	public void launchTheApplication()
//	{
//		js.executeScript("window.location=arguments[0]", "https://www.amazon.in/");
//	}
	
	//scroll to top of the page
//	@Test
//	public void scrollToTopOfThePage()
//	{
//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
//		WebElement element=driver.findElement(By.xpath("//span[text()='Minimum 40% off | Ironing board & more']/ancestor::div[@class='a-cardui _Zmx1a_fluidQuadImageLabel_3b-Iv']/descendant::span[text()='See more']"));
//		js.executeScript("arguments[0].scrollIntoView()",element);
//		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
//	}
	
//	@Test
//	public void scrollByLocation()
//	{
//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
//		WebElement element=driver.findElement(By.xpath("//span[text()='Minimum 40% off | Ironing board & more']/ancestor::div[@class='a-cardui _Zmx1a_fluidQuadImageLabel_3b-Iv']/descendant::span[text()='See more']"));
//		Point loc= element.getLocation();
//		int x=loc.getX();
//		int y=loc.getY();
//		js.executeScript("window.scrollBy("+x+","+y+")");	
//		
//	}
	
}
