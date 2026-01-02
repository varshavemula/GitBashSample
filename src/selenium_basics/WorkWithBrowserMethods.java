package selenium_basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WorkWithBrowserMethods {

	public static void main(String []args) throws InterruptedException
	{
		//launch a chrome browser
		
		//Selenium 4.12.0
		
		// Create a Object of ChromeDrive Class
		//ChromeDriver driver=new ChromeDriver();
		
		//Create an Object for Firefox Driver
		//FirefoxDriver driver=new FirefoxDriver();
		
		//UpCasting to WebDriver
		WebDriver driver=new ChromeDriver();
		
		//Browser Actions or WebDriver methods
		
		//Navigate to URL
		driver.get("https://www.google.co.in");
		
		//to Print the Title of the URL
		String title=driver.getTitle();
		System.out.println(title);
		
		//get the current URL
	    String currentUrl=	driver.getCurrentUrl();
	    System.out.println(currentUrl);
	     
	    //to Print the page source
	   String pageSource= driver.getPageSource();
	   System.out.println(pageSource);
	   
	   //close the browser (only the parent window)
	   //driver.close();
	  // driver.quit();
	   
	   driver.navigate().to("https://demowebshop.tricentis.com/");
	   Thread.sleep(2000);
	   
	   driver.navigate().back();
	   Thread.sleep(2000);
	   
	   driver.navigate().forward();
	   Thread.sleep(2000);
	   
	   driver.navigate().refresh();
	   Thread.sleep(2000);
	   
	   //to maximize the window
	   driver.manage().window().maximize();
	   Thread.sleep(2000);
	   
	   //to minimize the window
	   driver.manage().window().minimize();
	   Thread.sleep(2000);
	   driver.manage().window().maximize();
	   Thread.sleep(2000);
	   driver.quit();
	}
}
