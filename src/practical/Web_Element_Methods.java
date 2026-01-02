package practical;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Web_Element_Methods {

	public static void main(String []args) throws InterruptedException
	{
	/*	WebDriver driver=new ChromeDriver();
		driver.get("https://www.starbucks.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	*/	
		//Actions
		//click on Sign in Button
	/*	driver.findElement(By.xpath("(//a[text()='Sign in'])[1]")).click();
		driver.findElement(By.id("username")).sendKeys("varshagowda538@gmail.com");
		driver.findElement(By.id("password")).sendKeys("Varsha@123");
		Thread.sleep(1000);
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.id("password")).sendKeys("Varsha@123");
		driver.findElement(By.xpath("//button[@type='submit']")).submit();
		driver.quit()
		
	*/
		
		//Getters
		//Get Text of GiftCards Link
	/*	String gc_text_val=driver.findElement(By.xpath("//a[text()='Gift Cards']")).getText();
		System.out.println( gc_text_val);
	
		String svg_Fontfamily=driver.findElement(By.xpath("(//*[local-name()='svg'])[2]")).getCssValue("font-family");
		System.out.println(svg_Fontfamily);
		
		String classVal_of_Button=driver.findElement(By.linkText("Order a seasonal treat")).getAttribute("class");
		System.out.println(classVal_of_Button);
		driver.quit();
	*/
		
		//Verification
	/*	driver.findElement(By.xpath("(//a[text()='Sign in'])[1]")).click();
		if(driver.findElement(By.id("username")).isDisplayed())
		{
		driver.findElement(By.id("username")).sendKeys("varshagowda538@gmail.com");
		}
		if(driver.findElement(By.id("username")).isEnabled())
		{
			driver.findElement(By.xpath("//button[@type='submit']")).submit();
		}
		boolean checkSvg=driver.findElement(By.xpath("(//*[local-name()='svg'])[6]")).isSelected();
		System.out.println(checkSvg);
		Thread.sleep(1000);
		driver.quit();
		*/
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//div[contains(text(),'From')]")).click();
		driver.findElement(By.xpath("//input[@id='srcDest']")).sendKeys("Hyderabad");
		driver.findElement(By.xpath("//div[text()='Miyapur' and @role='heading']")).click();
		Thread.sleep(1000);
	    
	    driver.findElement(By.xpath("//input[@id='srcDest']")).sendKeys("Bangalore");
	    driver.findElement(By.xpath("//div[text()='Bangalore' and @role='heading']")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//button[text()='Search buses']")).click();
	    Thread.sleep(2000); 
	    Actions action=new Actions(driver);
	    action.scrollToElement(driver.findElement(By.xpath("//div[text()='Mythri Tours And Travels']"))).perform();
	    driver.findElement(By.xpath("//ancestor::li[@id='36797204']//button[contains(text(),'View seats')]")).click();
	    
						
	}
}
