package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Work_With_WebElement_Methods {

	public static void main(String []args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//Actions
	/*	driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		Thread.sleep(1000);
		driver.findElement(By.id("small-searchterms")).clear();
		driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
		driver.findElement(By.xpath("//input[@type='submit']")).submit();*/
		
		//Getters
	  /*  String text=driver.findElement(By.linkText("Register")).getText();
	    System.out.println(text);
	    driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
	    driver.findElement(By.xpath("//input[@type='submit']")).click();
	    Thread.sleep(1000);
	    String searchPage_text=driver.findElement(By.xpath("//h1[text()='Search']")).getText();
	    System.out.println(searchPage_text);*/
		  //String subscribe_value=driver.findElement(By.id("newsletter-subscribe-button")).getAttribute("value");
	 //  System.out.println(subscribe_value);
	 //  String textfield_value=driver.findElement(By.id("small-searchterms")).getAttribute("value");
	 //  System.out.println(textfield_value);
	 //  driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
	//   String textfield_val=driver.findElement(By.id("small-searchterms")).getAttribute("value");
	//   System.out.println(textfield_val);
		
		//get css value
		//String registerLink_color=driver.findElement(By.linkText("Register")).getCssValue("color");
		//System.out.println(registerLink_color);
		
		
		//Verification
	/*	if(driver.findElement(By.id("small-searchterms")).isDisplayed())
		{
			driver.findElement(By.id("small-searchterms")).sendKeys("Books");
		}
		
		//check if search button is enabled
		if( driver.findElement(By.xpath("//input[@type='submit']")).isEnabled())
		{
			 driver.findElement(By.xpath("//input[@type='submit']")).click();
		}
		*/
		//click on radio button excellent
		driver.findElement(By.id("pollanswers-1")).click();
		//verify if the radio button is selected or not
		if(driver.findElement(By.id("pollanswers-1")).isSelected())
		{
			System.out.println("The Excellent Radio Button is selected Successfully");
		}
		driver.quit();
	}
}
