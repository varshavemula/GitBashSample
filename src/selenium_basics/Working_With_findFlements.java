package selenium_basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Working_With_findFlements {

	public static void main(String []args) throws InterruptedException
	{
		
	   WebDriver driver=new ChromeDriver();
	   driver.get("https://demowebshop.tricentis.com/");
	   driver.manage().window().maximize();
	   Thread.sleep(2000);
	   
	   //Working with findElements
	 /*  List<WebElement> textfield= driver.findElements(By.xpath("//input[@type='text']"));
	   System.out.println(textfield);
	   for(int i=0;i<=textfield.size();i++)
	   {
		   textfield.get(i).sendKeys("Mobiles");
	   }*/
	   
	   //get all the links on the webpage
	   List<WebElement> links=driver.findElements(By.xpath("//a"));
	   //iterate over the collection of links
	 /*  for(int i=0;i<=links.size();i++)
	   {
		   String text=links.get(i).getText();
		   System.out.println(text);
	   }
	 */
	   
	   //iterate over the collection of links
	/*   for(WebElement element:links)
	   {
		  String url=element.getAttribute("href");
		  System.out.println(url);
	   }
	  */
	   
	   List<WebElement> radio=driver.findElements(By.xpath("//input[@type='radio']"));
	   for(WebElement element: radio)
	   {
		   element.click();
		   System.out.println(element.isSelected());
	   }
	   
	   driver.quit();
	}
}
